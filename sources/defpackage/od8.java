package defpackage;
public final class od8 implements ut7 {
    public final int a;
    public final mkc b;
    public final ut7[] c;

    public od8(int i, mkc mkcVar, ut7[] ut7VarArr) {
        this.a = i;
        this.b = mkcVar;
        this.c = ut7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                mkc mkcVar = this.b;
                if (mkcVar != null) {
                    mkcVar.a(iArr);
                }
                yt7.e().n(this.c[0], i3);
            }
        }
    }
}
