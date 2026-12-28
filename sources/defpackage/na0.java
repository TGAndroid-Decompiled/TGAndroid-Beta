package defpackage;
public final class na0 extends b13 {
    public final int a;

    public na0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b13) {
            if (this.a == ((na0) ((b13) obj)).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a;
    }

    public final String toString() {
        return emb.k(new StringBuilder("ProfilingTrigger{trigger="), this.a, "}");
    }
}
