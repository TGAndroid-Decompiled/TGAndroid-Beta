package defpackage;
public final class i90 extends c13 {
    public final int a;

    public i90(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c13) {
            if (this.a == ((i90) ((c13) obj)).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a;
    }

    public final String toString() {
        return dn9.l(new StringBuilder("ProfilingTrigger{trigger="), this.a, "}");
    }
}
