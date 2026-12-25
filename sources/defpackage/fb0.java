package defpackage;
public final class fb0 extends c43 {
    public final int a;

    public fb0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c43) {
            if (this.a == ((fb0) ((c43) obj)).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a;
    }

    public final String toString() {
        return bxb.j(new StringBuilder("ProfilingTrigger{trigger="), this.a, "}");
    }
}
