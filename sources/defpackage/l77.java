package defpackage;
public final class l77 extends d97 {
    public final String a;
    public final k77 b;

    public l77(String str, k77 k77Var) {
        this.a = str;
        this.b = k77Var;
    }

    @Override
    public final void f(int i) {
        k77 k77Var;
        String str = this.a;
        if (str != null && (k77Var = this.b) != null) {
            k77Var.q(i, str);
        }
    }

    @Override
    public final void i(int i) {
        k77 k77Var;
        String str = this.a;
        if (str != null && (k77Var = this.b) != null) {
            k77Var.r(i, str);
        }
    }
}
