package defpackage;
public final class ka5 implements qmc {
    public final ya5 a;
    public final boolean[] b;
    public final o61 c;
    public final o61 d;
    public final cb5 e;
    public final dr7 f;
    public final boolean[] g;
    public final rxb h;

    public ka5(ya5 ya5Var, boolean[] zArr, o61 o61Var, o61 o61Var2, cb5 cb5Var, dr7 dr7Var, boolean[] zArr2, rxb rxbVar) {
        this.a = ya5Var;
        this.b = zArr;
        this.c = o61Var;
        this.d = o61Var2;
        this.e = cb5Var;
        this.f = dr7Var;
        this.g = zArr2;
        this.h = rxbVar;
    }

    @Override
    public final void a(Object obj) {
        o61 o61Var;
        Boolean bool = (Boolean) obj;
        ya5 ya5Var = this.a;
        if (!ya5Var.m && !ya5Var.n) {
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
                this.e.e(ya5Var, bool.booleanValue(), new oa5(o61Var2, o61Var3, this.f, this.g, this.h, ya5Var, zArr));
            }
        }
    }
}
