package defpackage;
public final class t95 implements xkc {
    public final ha5 a;
    public final boolean[] b;
    public final l61 c;
    public final l61 d;
    public final la5 e;
    public final hq7 f;
    public final boolean[] g;
    public final ewb h;

    public t95(ha5 ha5Var, boolean[] zArr, l61 l61Var, l61 l61Var2, la5 la5Var, hq7 hq7Var, boolean[] zArr2, ewb ewbVar) {
        this.a = ha5Var;
        this.b = zArr;
        this.c = l61Var;
        this.d = l61Var2;
        this.e = la5Var;
        this.f = hq7Var;
        this.g = zArr2;
        this.h = ewbVar;
    }

    @Override
    public final void a(Object obj) {
        l61 l61Var;
        Boolean bool = (Boolean) obj;
        ha5 ha5Var = this.a;
        if (!ha5Var.m && !ha5Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                l61 l61Var2 = this.c;
                l61Var2.setEnabled(false);
                l61 l61Var3 = this.d;
                l61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    l61Var = l61Var3;
                } else {
                    l61Var = l61Var2;
                }
                l61Var.setLoading(true);
                this.e.e(ha5Var, bool.booleanValue(), new x95(l61Var2, l61Var3, this.f, this.g, this.h, ha5Var, zArr));
            }
        }
    }
}
