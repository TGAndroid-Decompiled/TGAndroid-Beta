package defpackage;
public final class sf8 implements qv7 {
    public final int a;
    public final cnc b;
    public final qv7[] c;

    public sf8(int i, cnc cncVar, qv7[] qv7VarArr) {
        this.a = i;
        this.b = cncVar;
        this.c = qv7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                cnc cncVar = this.b;
                if (cncVar != null) {
                    cncVar.a(iArr);
                }
                uv7.e().n(this.c[0], i3);
            }
        }
    }
}
