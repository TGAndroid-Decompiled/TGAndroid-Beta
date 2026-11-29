package defpackage;
public final class i98 implements kp7 {
    public final int a;
    public final rfc b;
    public final kp7[] c;

    public i98(int i, rfc rfcVar, kp7[] kp7VarArr) {
        this.a = i;
        this.b = rfcVar;
        this.c = kp7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                rfc rfcVar = this.b;
                if (rfcVar != null) {
                    rfcVar.a(iArr);
                }
                op7.e().n(this.c[0], i3);
            }
        }
    }
}
