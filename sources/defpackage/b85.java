package defpackage;
public final class b85 implements qic {
    public final p85 a;
    public final boolean[] b;
    public final b61 c;
    public final b61 d;
    public final t85 e;
    public final vo7 f;
    public final boolean[] g;
    public final stb h;

    public b85(p85 p85Var, boolean[] zArr, b61 b61Var, b61 b61Var2, t85 t85Var, vo7 vo7Var, boolean[] zArr2, stb stbVar) {
        this.a = p85Var;
        this.b = zArr;
        this.c = b61Var;
        this.d = b61Var2;
        this.e = t85Var;
        this.f = vo7Var;
        this.g = zArr2;
        this.h = stbVar;
    }

    @Override
    public final void a(Object obj) {
        b61 b61Var;
        Boolean bool = (Boolean) obj;
        p85 p85Var = this.a;
        if (!p85Var.m && !p85Var.n) {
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
                this.e.e(p85Var, bool.booleanValue(), new f85(b61Var2, b61Var3, this.f, this.g, this.h, p85Var, zArr));
            }
        }
    }
}
