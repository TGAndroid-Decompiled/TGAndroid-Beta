package defpackage;
public final class fu7 implements qmc {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final vl4 d;
    public final boolean e;

    public fu7(boolean[] zArr, int[] iArr, boolean z, vl4 vl4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = vl4Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        vl4 vl4Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (vl4Var = this.d) != null) {
            jt7 jt7Var = (jt7) vl4Var.b;
            if (!jt7Var.h) {
                if (this.e) {
                    jt7Var.t1(1, true);
                }
                bm.g3(new is7(jt7Var, (byte) 3), 150L);
            }
        }
    }
}
