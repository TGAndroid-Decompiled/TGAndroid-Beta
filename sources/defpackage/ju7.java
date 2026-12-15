package defpackage;
public final class ju7 implements zmc {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final yl4 d;
    public final boolean e;

    public ju7(boolean[] zArr, int[] iArr, boolean z, yl4 yl4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = yl4Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        yl4 yl4Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (yl4Var = this.d) != null) {
            nt7 nt7Var = (nt7) yl4Var.b;
            if (!nt7Var.h) {
                if (this.e) {
                    nt7Var.t1(1, true);
                }
                bm.g3(new ms7(nt7Var, (byte) 3), 150L);
            }
        }
    }
}
