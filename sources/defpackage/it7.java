package defpackage;
public final class it7 implements xkc {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final fj4 d;
    public final boolean e;

    public it7(boolean[] zArr, int[] iArr, boolean z, fj4 fj4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = fj4Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        fj4 fj4Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (fj4Var = this.d) != null) {
            ms7 ms7Var = (ms7) fj4Var.b;
            if (!ms7Var.h) {
                if (this.e) {
                    ms7Var.u1(1, true);
                }
                am.g3(new mr7(ms7Var, (byte) 3), 150L);
            }
        }
    }
}
