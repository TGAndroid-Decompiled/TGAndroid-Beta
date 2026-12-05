package defpackage;
public final class j90 extends c13 {
    public final int a;

    public j90(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c13) {
            if (this.a == ((j90) ((c13) obj)).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a;
    }

    public final String toString() {
        return io9.k(new StringBuilder("ProfilingTrigger{trigger="), this.a, "}");
    }
}
