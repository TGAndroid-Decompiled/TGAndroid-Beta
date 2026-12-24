package defpackage;
public final class r17 extends k37 {
    public final String a;
    public final q17 b;

    public r17(String str, q17 q17Var) {
        this.a = str;
        this.b = q17Var;
    }

    @Override
    public final void f(int i) {
        q17 q17Var;
        String str = this.a;
        if (str != null && (q17Var = this.b) != null) {
            q17Var.q(i, str);
        }
    }

    @Override
    public final void i(int i) {
        q17 q17Var;
        String str = this.a;
        if (str != null && (q17Var = this.b) != null) {
            q17Var.r(i, str);
        }
    }
}
