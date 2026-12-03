package defpackage;
public final class j90 extends d13 {
    public final int a;

    public j90(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d13) {
            if (this.a == ((j90) ((d13) obj)).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a;
    }

    public final String toString() {
        return ep9.k(new StringBuilder("ProfilingTrigger{trigger="), this.a, "}");
    }
}
