package defpackage;
public final class ps7 implements mkc {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final xu4 d;
    public final boolean e;

    public ps7(boolean[] zArr, int[] iArr, boolean z, xu4 xu4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = xu4Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        xu4 xu4Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (xu4Var = this.d) != null) {
            rr7 rr7Var = (rr7) xu4Var.b;
            if (!rr7Var.h) {
                if (this.e) {
                    rr7Var.q1(1, true);
                }
                ul.f3(new rq7(rr7Var, (byte) 5), 150L);
            }
        }
    }
}
