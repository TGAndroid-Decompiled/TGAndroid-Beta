package defpackage;
public final class s77 extends k97 {
    public final String a;
    public final r77 b;

    public s77(String str, r77 r77Var) {
        this.a = str;
        this.b = r77Var;
    }

    @Override
    public final void f(int i) {
        r77 r77Var;
        String str = this.a;
        if (str != null && (r77Var = this.b) != null) {
            r77Var.q(i, str);
        }
    }

    @Override
    public final void i(int i) {
        r77 r77Var;
        String str = this.a;
        if (str != null && (r77Var = this.b) != null) {
            r77Var.r(i, str);
        }
    }
}
