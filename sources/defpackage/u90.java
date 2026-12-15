package defpackage;
public final class u90 extends w13 {
    public final int a;

    public u90(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w13) {
            if (this.a == ((u90) ((w13) obj)).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a;
    }

    public final String toString() {
        return ps9.k(new StringBuilder("ProfilingTrigger{trigger="), this.a, "}");
    }
}
