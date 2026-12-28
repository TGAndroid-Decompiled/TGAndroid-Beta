package defpackage;
public final class o07 extends f27 {
    public final String a;
    public final n07 b;

    public o07(String str, n07 n07Var) {
        this.a = str;
        this.b = n07Var;
    }

    @Override
    public final void f(int i) {
        n07 n07Var;
        String str = this.a;
        if (str != null && (n07Var = this.b) != null) {
            n07Var.q(i, str);
        }
    }

    @Override
    public final void i(int i) {
        n07 n07Var;
        String str = this.a;
        if (str != null && (n07Var = this.b) != null) {
            n07Var.r(i, str);
        }
    }
}
