package defpackage;
public final class n90 extends i13 {
    public final o90 a;

    public n90(o90 o90Var) {
        this.a = o90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i13) {
            return this.a.equals(((n90) ((i13) obj)).a);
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
