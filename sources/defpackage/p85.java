package defpackage;
public final class p85 implements mkc {
    public final d95 a;
    public final boolean[] b;
    public final g61 c;
    public final g61 d;
    public final h95 e;
    public final mp7 f;
    public final boolean[] g;
    public final nvb h;

    public p85(d95 d95Var, boolean[] zArr, g61 g61Var, g61 g61Var2, h95 h95Var, mp7 mp7Var, boolean[] zArr2, nvb nvbVar) {
        this.a = d95Var;
        this.b = zArr;
        this.c = g61Var;
        this.d = g61Var2;
        this.e = h95Var;
        this.f = mp7Var;
        this.g = zArr2;
        this.h = nvbVar;
    }

    @Override
    public final void a(Object obj) {
        g61 g61Var;
        Boolean bool = (Boolean) obj;
        d95 d95Var = this.a;
        if (!d95Var.m && !d95Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                g61 g61Var2 = this.c;
                g61Var2.setEnabled(false);
                g61 g61Var3 = this.d;
                g61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    g61Var = g61Var3;
                } else {
                    g61Var = g61Var2;
                }
                g61Var.setLoading(true);
                this.e.e(d95Var, bool.booleanValue(), new t85(g61Var2, g61Var3, this.f, this.g, this.h, d95Var, zArr));
            }
        }
    }
}
