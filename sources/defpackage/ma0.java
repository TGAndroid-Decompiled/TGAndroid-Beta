package defpackage;
public final class ma0 extends d13 {
    public final na0 a;

    public ma0(na0 na0Var) {
        this.a = na0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d13) {
            return this.a.equals(((ma0) ((d13) obj)).a);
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
