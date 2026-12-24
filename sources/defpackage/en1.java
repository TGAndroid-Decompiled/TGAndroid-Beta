package defpackage;
public final class en1 extends ln1 {
    public final ln1 a;
    public final ln1 b;

    public en1(ln1 ln1Var, ln1 ln1Var2) {
        this.a = ln1Var;
        ln1Var2.getClass();
        this.b = ln1Var2;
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
