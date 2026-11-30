package defpackage;
public final class f55 implements gfc {
    public final t55 a;
    public final boolean[] b;
    public final d51 c;
    public final d51 d;
    public final x55 e;
    public final dm7 f;
    public final boolean[] g;
    public final kqb h;

    public f55(t55 t55Var, boolean[] zArr, d51 d51Var, d51 d51Var2, x55 x55Var, dm7 dm7Var, boolean[] zArr2, kqb kqbVar) {
        this.a = t55Var;
        this.b = zArr;
        this.c = d51Var;
        this.d = d51Var2;
        this.e = x55Var;
        this.f = dm7Var;
        this.g = zArr2;
        this.h = kqbVar;
    }

    @Override
    public final void a(Object obj) {
        d51 d51Var;
        Boolean bool = (Boolean) obj;
        t55 t55Var = this.a;
        if (!t55Var.m && !t55Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                d51 d51Var2 = this.c;
                d51Var2.setEnabled(false);
                d51 d51Var3 = this.d;
                d51Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    d51Var = d51Var3;
                } else {
                    d51Var = d51Var2;
                }
                d51Var.setLoading(true);
                this.e.e(t55Var, bool.booleanValue(), new j55(d51Var2, d51Var3, this.f, this.g, this.h, t55Var, zArr));
            }
        }
    }
}
