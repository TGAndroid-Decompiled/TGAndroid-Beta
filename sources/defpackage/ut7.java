package defpackage;
public final class ut7 implements glc {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final so4 d;
    public final boolean e;

    public ut7(boolean[] zArr, int[] iArr, boolean z, so4 so4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = so4Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        so4 so4Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (so4Var = this.d) != null) {
            zs7 zs7Var = (zs7) so4Var.b;
            if (!zs7Var.h) {
                if (this.e) {
                    zs7Var.s1(1, true);
                }
                bm.g3(new zr7(zs7Var, (byte) 3), 150L);
            }
        }
    }
}
