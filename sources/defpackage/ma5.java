package defpackage;
public final class ma5 implements xmc {
    public final ab5 a;
    public final boolean[] b;
    public final o61 c;
    public final o61 d;
    public final eb5 e;
    public final gr7 f;
    public final boolean[] g;
    public final yxb h;

    public ma5(ab5 ab5Var, boolean[] zArr, o61 o61Var, o61 o61Var2, eb5 eb5Var, gr7 gr7Var, boolean[] zArr2, yxb yxbVar) {
        this.a = ab5Var;
        this.b = zArr;
        this.c = o61Var;
        this.d = o61Var2;
        this.e = eb5Var;
        this.f = gr7Var;
        this.g = zArr2;
        this.h = yxbVar;
    }

    @Override
    public final void a(Object obj) {
        o61 o61Var;
        Boolean bool = (Boolean) obj;
        ab5 ab5Var = this.a;
        if (!ab5Var.m && !ab5Var.n) {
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
                this.e.e(ab5Var, bool.booleanValue(), new qa5(o61Var2, o61Var3, this.f, this.g, this.h, ab5Var, zArr));
            }
        }
    }
}
