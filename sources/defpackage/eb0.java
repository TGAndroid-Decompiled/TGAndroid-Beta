package defpackage;
public final class eb0 extends f43 {
    public final fb0 a;

    public eb0(fb0 fb0Var) {
        this.a = fb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f43) {
            return this.a.equals(((eb0) ((f43) obj)).a);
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
