package defpackage;
public final class ia0 extends nz2 {
    public final int a;

    public ia0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nz2) {
            if (this.a == ((ia0) ((nz2) obj)).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a;
    }

    public final String toString() {
        return loa.l(new StringBuilder("ProfilingTrigger{trigger="), this.a, "}");
    }
}
