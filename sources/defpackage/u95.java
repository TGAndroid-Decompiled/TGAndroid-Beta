package defpackage;
public final class u95 implements glc {
    public final ia5 a;
    public final boolean[] b;
    public final l61 c;
    public final l61 d;
    public final ma5 e;
    public final uq7 f;
    public final boolean[] g;
    public final iwb h;

    public u95(ia5 ia5Var, boolean[] zArr, l61 l61Var, l61 l61Var2, ma5 ma5Var, uq7 uq7Var, boolean[] zArr2, iwb iwbVar) {
        this.a = ia5Var;
        this.b = zArr;
        this.c = l61Var;
        this.d = l61Var2;
        this.e = ma5Var;
        this.f = uq7Var;
        this.g = zArr2;
        this.h = iwbVar;
    }

    @Override
    public final void a(Object obj) {
        l61 l61Var;
        Boolean bool = (Boolean) obj;
        ia5 ia5Var = this.a;
        if (!ia5Var.m && !ia5Var.n) {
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
                this.e.e(ia5Var, bool.booleanValue(), new y95(l61Var2, l61Var3, this.f, this.g, this.h, ia5Var, zArr));
            }
        }
    }
}
