package defpackage;
public final class cc5 implements ubf {
    public final rc5 a;
    public final boolean[] b;
    public final w61 c;
    public final w61 d;
    public final uc5 e;
    public final ts7 f;
    public final boolean[] g;
    public final ule h;

    public cc5(rc5 rc5Var, boolean[] zArr, w61 w61Var, w61 w61Var2, uc5 uc5Var, ts7 ts7Var, boolean[] zArr2, ule uleVar) {
        this.a = rc5Var;
        this.b = zArr;
        this.c = w61Var;
        this.d = w61Var2;
        this.e = uc5Var;
        this.f = ts7Var;
        this.g = zArr2;
        this.h = uleVar;
    }

    @Override
    public final void a(Object obj) {
        w61 w61Var;
        Boolean bool = (Boolean) obj;
        rc5 rc5Var = this.a;
        if (!rc5Var.m && !rc5Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                w61 w61Var2 = this.c;
                w61Var2.setEnabled(false);
                w61 w61Var3 = this.d;
                w61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    w61Var = w61Var3;
                } else {
                    w61Var = w61Var2;
                }
                w61Var.setLoading(true);
                this.e.e(rc5Var, bool.booleanValue(), new gc5(w61Var2, w61Var3, this.f, this.g, this.h, rc5Var, zArr));
            }
        }
    }
}
