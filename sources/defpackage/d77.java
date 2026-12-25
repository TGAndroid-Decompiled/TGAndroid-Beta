package defpackage;
public final class d77 extends v87 {
    public final String a;
    public final c77 b;

    public d77(String str, c77 c77Var) {
        this.a = str;
        this.b = c77Var;
    }

    @Override
    public final void f(int i) {
        c77 c77Var;
        String str = this.a;
        if (str != null && (c77Var = this.b) != null) {
            c77Var.q(i, str);
        }
    }

    @Override
    public final void i(int i) {
        c77 c77Var;
        String str = this.a;
        if (str != null && (c77Var = this.b) != null) {
            c77Var.r(i, str);
        }
    }
}
