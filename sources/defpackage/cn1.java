package defpackage;
public final class cn1 extends jn1 {
    public final jn1 a;
    public final jn1 b;

    public cn1(jn1 jn1Var, jn1 jn1Var2) {
        this.a = jn1Var;
        jn1Var2.getClass();
        this.b = jn1Var2;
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
