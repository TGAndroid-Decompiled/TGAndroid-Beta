package defpackage;
public final class jg5 implements cxc {
    public final xg5 a;
    public final boolean[] b;
    public final d81 c;
    public final d81 d;
    public final bh5 e;
    public final jy7 f;
    public final boolean[] g;
    public final z6c h;

    public jg5(xg5 xg5Var, boolean[] zArr, d81 d81Var, d81 d81Var2, bh5 bh5Var, jy7 jy7Var, boolean[] zArr2, z6c z6cVar) {
        this.a = xg5Var;
        this.b = zArr;
        this.c = d81Var;
        this.d = d81Var2;
        this.e = bh5Var;
        this.f = jy7Var;
        this.g = zArr2;
        this.h = z6cVar;
    }

    @Override
    public final void a(Object obj) {
        d81 d81Var;
        Boolean bool = (Boolean) obj;
        xg5 xg5Var = this.a;
        if (!xg5Var.m && !xg5Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                d81 d81Var2 = this.c;
                d81Var2.setEnabled(false);
                d81 d81Var3 = this.d;
                d81Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    d81Var = d81Var3;
                } else {
                    d81Var = d81Var2;
                }
                d81Var.setLoading(true);
                this.e.e(xg5Var, bool.booleanValue(), new ng5(d81Var2, d81Var3, this.f, this.g, this.h, xg5Var, zArr));
            }
        }
    }
}
