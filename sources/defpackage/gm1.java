package defpackage;
public final class gm1 extends nm1 {
    public final nm1 a;
    public final nm1 b;

    public gm1(nm1 nm1Var, nm1 nm1Var2) {
        this.a = nm1Var;
        nm1Var2.getClass();
        this.b = nm1Var2;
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
