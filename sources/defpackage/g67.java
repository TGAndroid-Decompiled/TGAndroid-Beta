package defpackage;
public final class g67 extends z77 {
    public final String a;
    public final f67 b;

    public g67(String str, f67 f67Var) {
        this.a = str;
        this.b = f67Var;
    }

    @Override
    public final void f(int i) {
        f67 f67Var;
        String str = this.a;
        if (str != null && (f67Var = this.b) != null) {
            f67Var.q(i, str);
        }
    }

    @Override
    public final void i(int i) {
        f67 f67Var;
        String str = this.a;
        if (str != null && (f67Var = this.b) != null) {
            f67Var.r(i, str);
        }
    }
}
