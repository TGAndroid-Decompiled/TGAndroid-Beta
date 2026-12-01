package defpackage;
public final class u80 extends k03 {
    public final v80 a;

    public u80(v80 v80Var) {
        this.a = v80Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k03) {
            return this.a.equals(((u80) ((k03) obj)).a);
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
