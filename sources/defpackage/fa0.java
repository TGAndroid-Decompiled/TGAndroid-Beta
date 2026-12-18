package defpackage;
public final class fa0 extends b33 {
    public final int a;

    public fa0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b33) {
            if (this.a == ((fa0) ((b33) obj)).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a;
    }

    public final String toString() {
        return cyb.h(new StringBuilder("ProfilingTrigger{trigger="), this.a, "}");
    }
}
