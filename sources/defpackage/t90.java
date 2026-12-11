package defpackage;
public final class t90 extends k13 {
    public final int a;

    public t90(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k13) {
            if (this.a == ((t90) ((k13) obj)).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a;
    }

    public final String toString() {
        return gp9.l(new StringBuilder("ProfilingTrigger{trigger="), this.a, "}");
    }
}
