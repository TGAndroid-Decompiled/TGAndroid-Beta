package defpackage;
public final class v17 extends m37 {
    public final String a;
    public final u17 b;

    public v17(String str, u17 u17Var) {
        this.a = str;
        this.b = u17Var;
    }

    @Override
    public final void f(int i) {
        u17 u17Var;
        String str = this.a;
        if (str != null && (u17Var = this.b) != null) {
            u17Var.q(i, str);
        }
    }

    @Override
    public final void i(int i) {
        u17 u17Var;
        String str = this.a;
        if (str != null && (u17Var = this.b) != null) {
            u17Var.r(i, str);
        }
    }
}
