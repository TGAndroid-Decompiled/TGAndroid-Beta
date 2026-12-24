package defpackage;
public final class fb0 extends e43 {
    public final int a;

    public fb0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e43) {
            if (this.a == ((fb0) ((e43) obj)).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a;
    }

    public final String toString() {
        return xyb.i(new StringBuilder("ProfilingTrigger{trigger="), this.a, "}");
    }
}
