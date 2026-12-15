package defpackage;
public final class p07 extends h27 {
    public final String a;
    public final o07 b;

    public p07(String str, o07 o07Var) {
        this.a = str;
        this.b = o07Var;
    }

    @Override
    public final void f(int i) {
        o07 o07Var;
        String str = this.a;
        if (str != null && (o07Var = this.b) != null) {
            o07Var.q(i, str);
        }
    }

    @Override
    public final void i(int i) {
        o07 o07Var;
        String str = this.a;
        if (str != null && (o07Var = this.b) != null) {
            o07Var.r(i, str);
        }
    }
}
