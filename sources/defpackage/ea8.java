package defpackage;
public final class ea8 implements hq7 {
    public final int a;
    public final ngc b;
    public final hq7[] c;

    public ea8(int i, ngc ngcVar, hq7[] hq7VarArr) {
        this.a = i;
        this.b = ngcVar;
        this.c = hq7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                ngc ngcVar = this.b;
                if (ngcVar != null) {
                    ngcVar.a(iArr);
                }
                lq7.e().n(this.c[0], i3);
            }
        }
    }
}
