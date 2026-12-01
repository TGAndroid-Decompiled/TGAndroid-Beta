package defpackage;
public final class f75 implements phc {
    public final t75 a;
    public final boolean[] b;
    public final o51 c;
    public final o51 d;
    public final x75 e;
    public final eo7 f;
    public final boolean[] g;
    public final vsb h;

    public f75(t75 t75Var, boolean[] zArr, o51 o51Var, o51 o51Var2, x75 x75Var, eo7 eo7Var, boolean[] zArr2, vsb vsbVar) {
        this.a = t75Var;
        this.b = zArr;
        this.c = o51Var;
        this.d = o51Var2;
        this.e = x75Var;
        this.f = eo7Var;
        this.g = zArr2;
        this.h = vsbVar;
    }

    @Override
    public final void a(Object obj) {
        o51 o51Var;
        Boolean bool = (Boolean) obj;
        t75 t75Var = this.a;
        if (!t75Var.m && !t75Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                o51 o51Var2 = this.c;
                o51Var2.setEnabled(false);
                o51 o51Var3 = this.d;
                o51Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    o51Var = o51Var3;
                } else {
                    o51Var = o51Var2;
                }
                o51Var.setLoading(true);
                this.e.e(t75Var, bool.booleanValue(), new j75(o51Var2, o51Var3, this.f, this.g, this.h, t75Var, zArr));
            }
        }
    }
}
