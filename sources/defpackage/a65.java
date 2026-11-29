package defpackage;
public final class a65 implements rfc {
    public final o65 a;
    public final boolean[] b;
    public final c61 c;
    public final c61 d;
    public final s65 e;
    public final ym7 f;
    public final boolean[] g;
    public final wqb h;

    public a65(o65 o65Var, boolean[] zArr, c61 c61Var, c61 c61Var2, s65 s65Var, ym7 ym7Var, boolean[] zArr2, wqb wqbVar) {
        this.a = o65Var;
        this.b = zArr;
        this.c = c61Var;
        this.d = c61Var2;
        this.e = s65Var;
        this.f = ym7Var;
        this.g = zArr2;
        this.h = wqbVar;
    }

    @Override
    public final void a(Object obj) {
        c61 c61Var;
        Boolean bool = (Boolean) obj;
        o65 o65Var = this.a;
        if (!o65Var.m && !o65Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                c61 c61Var2 = this.c;
                c61Var2.setEnabled(false);
                c61 c61Var3 = this.d;
                c61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    c61Var = c61Var3;
                } else {
                    c61Var = c61Var2;
                }
                c61Var.setLoading(true);
                this.e.e(o65Var, bool.booleanValue(), new e65(c61Var2, c61Var3, this.f, this.g, this.h, o65Var, zArr));
            }
        }
    }
}
