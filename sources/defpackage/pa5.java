package defpackage;
public final class pa5 implements cnc {
    public final eb5 a;
    public final boolean[] b;
    public final o61 c;
    public final o61 d;
    public final ib5 e;
    public final jr7 f;
    public final boolean[] g;
    public final cyb h;

    public pa5(eb5 eb5Var, boolean[] zArr, o61 o61Var, o61 o61Var2, ib5 ib5Var, jr7 jr7Var, boolean[] zArr2, cyb cybVar) {
        this.a = eb5Var;
        this.b = zArr;
        this.c = o61Var;
        this.d = o61Var2;
        this.e = ib5Var;
        this.f = jr7Var;
        this.g = zArr2;
        this.h = cybVar;
    }

    @Override
    public final void a(Object obj) {
        o61 o61Var;
        Boolean bool = (Boolean) obj;
        eb5 eb5Var = this.a;
        if (!eb5Var.m && !eb5Var.n) {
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
                this.e.e(eb5Var, bool.booleanValue(), new ua5(o61Var2, o61Var3, this.f, this.g, this.h, eb5Var, zArr));
            }
        }
    }
}
