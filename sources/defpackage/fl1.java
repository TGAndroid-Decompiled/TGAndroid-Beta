package defpackage;
public final class fl1 extends ml1 {
    public final ml1 a;
    public final ml1 b;

    public fl1(ml1 ml1Var, ml1 ml1Var2) {
        this.a = ml1Var;
        ml1Var2.getClass();
        this.b = ml1Var2;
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
