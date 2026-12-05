package defpackage;
public final class j85 implements fkc {
    public final x85 a;
    public final boolean[] b;
    public final b61 c;
    public final b61 d;
    public final b95 e;
    public final gp7 f;
    public final boolean[] g;
    public final hvb h;

    public j85(x85 x85Var, boolean[] zArr, b61 b61Var, b61 b61Var2, b95 b95Var, gp7 gp7Var, boolean[] zArr2, hvb hvbVar) {
        this.a = x85Var;
        this.b = zArr;
        this.c = b61Var;
        this.d = b61Var2;
        this.e = b95Var;
        this.f = gp7Var;
        this.g = zArr2;
        this.h = hvbVar;
    }

    @Override
    public final void a(Object obj) {
        b61 b61Var;
        Boolean bool = (Boolean) obj;
        x85 x85Var = this.a;
        if (!x85Var.m && !x85Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                b61 b61Var2 = this.c;
                b61Var2.setEnabled(false);
                b61 b61Var3 = this.d;
                b61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    b61Var = b61Var3;
                } else {
                    b61Var = b61Var2;
                }
                b61Var.setLoading(true);
                this.e.e(x85Var, bool.booleanValue(), new n85(b61Var2, b61Var3, this.f, this.g, this.h, x85Var, zArr));
            }
        }
    }
}
