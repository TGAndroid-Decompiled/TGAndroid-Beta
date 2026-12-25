package defpackage;
public final class k18 implements cxc {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final ci3 d;
    public final boolean e;

    public k18(boolean[] zArr, int[] iArr, boolean z, ci3 ci3Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = ci3Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        ci3 ci3Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (ci3Var = this.d) != null) {
            o08 o08Var = (o08) ci3Var.a;
            if (!o08Var.h) {
                if (this.e) {
                    o08Var.y1(1, true);
                }
                cn.h3(new oz7(o08Var, (byte) 4), 150L);
            }
        }
    }
}
