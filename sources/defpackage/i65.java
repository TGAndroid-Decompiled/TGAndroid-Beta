package defpackage;
public final class i65 implements ngc {
    public final w65 a;
    public final boolean[] b;
    public final d51 c;
    public final d51 d;
    public final a75 e;
    public final fn7 f;
    public final boolean[] g;
    public final trb h;

    public i65(w65 w65Var, boolean[] zArr, d51 d51Var, d51 d51Var2, a75 a75Var, fn7 fn7Var, boolean[] zArr2, trb trbVar) {
        this.a = w65Var;
        this.b = zArr;
        this.c = d51Var;
        this.d = d51Var2;
        this.e = a75Var;
        this.f = fn7Var;
        this.g = zArr2;
        this.h = trbVar;
    }

    @Override
    public final void a(Object obj) {
        d51 d51Var;
        Boolean bool = (Boolean) obj;
        w65 w65Var = this.a;
        if (!w65Var.m && !w65Var.n) {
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
                this.e.e(w65Var, bool.booleanValue(), new m65(d51Var2, d51Var3, this.f, this.g, this.h, w65Var, zArr));
            }
        }
    }
}
