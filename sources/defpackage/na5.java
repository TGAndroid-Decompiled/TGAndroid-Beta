package defpackage;
public final class na5 implements zmc {
    public final bb5 a;
    public final boolean[] b;
    public final o61 c;
    public final o61 d;
    public final fb5 e;
    public final hr7 f;
    public final boolean[] g;
    public final ayb h;

    public na5(bb5 bb5Var, boolean[] zArr, o61 o61Var, o61 o61Var2, fb5 fb5Var, hr7 hr7Var, boolean[] zArr2, ayb aybVar) {
        this.a = bb5Var;
        this.b = zArr;
        this.c = o61Var;
        this.d = o61Var2;
        this.e = fb5Var;
        this.f = hr7Var;
        this.g = zArr2;
        this.h = aybVar;
    }

    @Override
    public final void a(Object obj) {
        o61 o61Var;
        Boolean bool = (Boolean) obj;
        bb5 bb5Var = this.a;
        if (!bb5Var.m && !bb5Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                o61 o61Var2 = this.c;
                o61Var2.setEnabled(false);
                o61 o61Var3 = this.d;
                o61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    o61Var = o61Var3;
                } else {
                    o61Var = o61Var2;
                }
                o61Var.setLoading(true);
                this.e.e(bb5Var, bool.booleanValue(), new ra5(o61Var2, o61Var3, this.f, this.g, this.h, bb5Var, zArr));
            }
        }
    }
}
