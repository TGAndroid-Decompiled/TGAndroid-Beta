package defpackage;
public final class pf8 implements nv7 {
    public final int a;
    public final xmc b;
    public final nv7[] c;

    public pf8(int i, xmc xmcVar, nv7[] nv7VarArr) {
        this.a = i;
        this.b = xmcVar;
        this.c = nv7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                xmc xmcVar = this.b;
                if (xmcVar != null) {
                    xmcVar.a(iArr);
                }
                rv7.e().n(this.c[0], i3);
            }
        }
    }
}
