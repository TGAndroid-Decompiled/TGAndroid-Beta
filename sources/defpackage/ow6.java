package defpackage;
public final class ow6 extends gy6 {
    public final String a;
    public final nw6 b;

    public ow6(String str, nw6 nw6Var) {
        this.a = str;
        this.b = nw6Var;
    }

    @Override
    public final void f(int i) {
        nw6 nw6Var;
        String str = this.a;
        if (str != null && (nw6Var = this.b) != null) {
            nw6Var.q(i, str);
        }
    }

    @Override
    public final void i(int i) {
        nw6 nw6Var;
        String str = this.a;
        if (str != null && (nw6Var = this.b) != null) {
            nw6Var.r(i, str);
        }
    }
}
