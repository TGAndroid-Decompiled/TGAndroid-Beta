package defpackage;
public final class a85 implements qic {
    public final o85 a;
    public final boolean[] b;
    public final a61 c;
    public final a61 d;
    public final s85 e;
    public final vo7 f;
    public final boolean[] g;
    public final stb h;

    public a85(o85 o85Var, boolean[] zArr, a61 a61Var, a61 a61Var2, s85 s85Var, vo7 vo7Var, boolean[] zArr2, stb stbVar) {
        this.a = o85Var;
        this.b = zArr;
        this.c = a61Var;
        this.d = a61Var2;
        this.e = s85Var;
        this.f = vo7Var;
        this.g = zArr2;
        this.h = stbVar;
    }

    @Override
    public final void a(Object obj) {
        a61 a61Var;
        Boolean bool = (Boolean) obj;
        o85 o85Var = this.a;
        if (!o85Var.m && !o85Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                a61 a61Var2 = this.c;
                a61Var2.setEnabled(false);
                a61 a61Var3 = this.d;
                a61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    a61Var = a61Var3;
                } else {
                    a61Var = a61Var2;
                }
                a61Var.setLoading(true);
                this.e.e(o85Var, bool.booleanValue(), new e85(a61Var2, a61Var3, this.f, this.g, this.h, o85Var, zArr));
            }
        }
    }
}
