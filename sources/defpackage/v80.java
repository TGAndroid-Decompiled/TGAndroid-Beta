package defpackage;
public final class v80 extends j03 {
    public final int a;

    public v80(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j03) {
            if (this.a == ((v80) ((j03) obj)).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a;
    }

    public final String toString() {
        return jm9.k(new StringBuilder("ProfilingTrigger{trigger="), this.a, "}");
    }
}
