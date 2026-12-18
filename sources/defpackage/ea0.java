package defpackage;
public final class ea0 extends c33 {
    public final fa0 a;

    public ea0(fa0 fa0Var) {
        this.a = fa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c33) {
            return this.a.equals(((ea0) ((c33) obj)).a);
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
