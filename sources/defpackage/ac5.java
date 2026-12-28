package defpackage;
public final class ac5 implements d8f {
    public final pc5 a;
    public final boolean[] b;
    public final v61 c;
    public final v61 d;
    public final sc5 e;
    public final or7 f;
    public final boolean[] g;
    public final wie h;

    public ac5(pc5 pc5Var, boolean[] zArr, v61 v61Var, v61 v61Var2, sc5 sc5Var, or7 or7Var, boolean[] zArr2, wie wieVar) {
        this.a = pc5Var;
        this.b = zArr;
        this.c = v61Var;
        this.d = v61Var2;
        this.e = sc5Var;
        this.f = or7Var;
        this.g = zArr2;
        this.h = wieVar;
    }

    @Override
    public final void a(Object obj) {
        v61 v61Var;
        Boolean bool = (Boolean) obj;
        pc5 pc5Var = this.a;
        if (!pc5Var.m && !pc5Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                v61 v61Var2 = this.c;
                v61Var2.setEnabled(false);
                v61 v61Var3 = this.d;
                v61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    v61Var = v61Var3;
                } else {
                    v61Var = v61Var2;
                }
                v61Var.setLoading(true);
                this.e.e(pc5Var, bool.booleanValue(), new ec5(v61Var2, v61Var3, this.f, this.g, this.h, pc5Var, zArr));
            }
        }
    }
}
