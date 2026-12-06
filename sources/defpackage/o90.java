package defpackage;
public final class o90 extends h13 {
    public final int a;

    public o90(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h13) {
            if (this.a == ((o90) ((h13) obj)).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a;
    }

    public final String toString() {
        return to9.l(new StringBuilder("ProfilingTrigger{trigger="), this.a, "}");
    }
}
