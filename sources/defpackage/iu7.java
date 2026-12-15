package defpackage;
public final class iu7 implements xmc {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final xl4 d;
    public final boolean e;

    public iu7(boolean[] zArr, int[] iArr, boolean z, xl4 xl4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = xl4Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        xl4 xl4Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (xl4Var = this.d) != null) {
            mt7 mt7Var = (mt7) xl4Var.b;
            if (!mt7Var.h) {
                if (this.e) {
                    mt7Var.t1(1, true);
                }
                bm.g3(new ls7(mt7Var, (byte) 3), 150L);
            }
        }
    }
}
