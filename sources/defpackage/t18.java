package defpackage;
public final class t18 implements qhe {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final bl3 d;
    public final boolean e;

    public t18(boolean[] zArr, int[] iArr, boolean z, bl3 bl3Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = bl3Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        bl3 bl3Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (bl3Var = this.d) != null) {
            y08 y08Var = (y08) bl3Var.b;
            if (!y08Var.h) {
                if (this.e) {
                    y08Var.y1(1, true);
                }
                an.i3(new yz7(y08Var, (byte) 4), 150L);
            }
        }
    }
}
