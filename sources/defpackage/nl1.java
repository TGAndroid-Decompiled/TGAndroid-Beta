package defpackage;
public final class nl1 extends ul1 {
    public final ul1 a;
    public final ul1 b;

    public nl1(ul1 ul1Var, ul1 ul1Var2) {
        this.a = ul1Var;
        ul1Var2.getClass();
        this.b = ul1Var2;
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
