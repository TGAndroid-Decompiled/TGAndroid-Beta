package defpackage;
public final class mk1 extends tk1 {
    public final tk1 a;
    public final tk1 b;

    public mk1(tk1 tk1Var, tk1 tk1Var2) {
        this.a = tk1Var;
        tk1Var2.getClass();
        this.b = tk1Var2;
    }

    @Override
    public final boolean b(char c) {
        if (this.a.b(c) && this.b.b(c)) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
