package defpackage;
public final class ov7 implements cqc {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final gm3 d;
    public final boolean e;

    public ov7(boolean[] zArr, int[] iArr, boolean z, gm3 gm3Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = gm3Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        gm3 gm3Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (gm3Var = this.d) != null) {
            su7 su7Var = (su7) gm3Var.b;
            if (!su7Var.h) {
                if (this.e) {
                    su7Var.r1(1, true);
                }
                bm.h3(new qt7(su7Var, (byte) 4), 150L);
            }
        }
    }
}
