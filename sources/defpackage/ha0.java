package defpackage;
public final class ha0 extends oz2 {
    public final ia0 a;

    public ha0(ia0 ia0Var) {
        this.a = ia0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oz2) {
            return this.a.equals(((ha0) ((oz2) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return "ProfilingManagerInfo{profilingTrigger=" + this.a + "}";
    }
}
