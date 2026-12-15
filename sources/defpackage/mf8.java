package defpackage;
public final class mf8 implements kv7 {
    public final int a;
    public final qmc b;
    public final kv7[] c;

    public mf8(int i, qmc qmcVar, kv7[] kv7VarArr) {
        this.a = i;
        this.b = qmcVar;
        this.c = kv7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                qmc qmcVar = this.b;
                if (qmcVar != null) {
                    qmcVar.a(iArr);
                }
                ov7.e().n(this.c[0], i3);
            }
        }
    }
}
