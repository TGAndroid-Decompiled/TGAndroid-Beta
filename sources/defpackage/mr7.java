package defpackage;
public final class mr7 implements yjf {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final lh3 d;
    public final boolean e;

    public mr7(boolean[] zArr, int[] iArr, boolean z, lh3 lh3Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = lh3Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        lh3 lh3Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (lh3Var = this.d) != null) {
            rq7 rq7Var = (rq7) lh3Var.b;
            if (!rq7Var.h) {
                if (this.e) {
                    rq7Var.y1(1, true);
                }
                pm.i3(new rp7(rq7Var, (byte) 4), 150L);
            }
        }
    }
}
