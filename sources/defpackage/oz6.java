package defpackage;
public final class oz6 extends h17 {
    public final String a;
    public final nz6 b;

    public oz6(String str, nz6 nz6Var) {
        this.a = str;
        this.b = nz6Var;
    }

    @Override
    public final void f(int i) {
        nz6 nz6Var;
        String str = this.a;
        if (str != null && (nz6Var = this.b) != null) {
            nz6Var.q(i, str);
        }
    }

    @Override
    public final void i(int i) {
        nz6 nz6Var;
        String str = this.a;
        if (str != null && (nz6Var = this.b) != null) {
            nz6Var.r(i, str);
        }
    }
}
