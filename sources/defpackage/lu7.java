package defpackage;
public final class lu7 implements cnc {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final yl4 d;
    public final boolean e;

    public lu7(boolean[] zArr, int[] iArr, boolean z, yl4 yl4Var, boolean z2) {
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
            pt7 pt7Var = (pt7) yl4Var.b;
            if (!pt7Var.h) {
                if (this.e) {
                    pt7Var.t1(1, true);
                }
                bm.g3(new os7(pt7Var, (byte) 3), 150L);
            }
        }
    }
}
