package defpackage;
public final class l90 extends l03 {
    public final int a;

    public l90(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l03) {
            if (this.a == ((l90) ((l03) obj)).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a;
    }

    public final String toString() {
        return mk9.l(new StringBuilder("ProfilingTrigger{trigger="), this.a, "}");
    }
}
