package defpackage;
public final class kl1 extends rl1 {
    public final rl1 a;
    public final rl1 b;

    public kl1(rl1 rl1Var, rl1 rl1Var2) {
        this.a = rl1Var;
        rl1Var2.getClass();
        this.b = rl1Var2;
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
