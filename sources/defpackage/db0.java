package defpackage;
public final class db0 extends w33 {
    public final int a;

    public db0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w33) {
            if (this.a == ((db0) ((w33) obj)).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a;
    }

    public final String toString() {
        return ayb.j(new StringBuilder("ProfilingTrigger{trigger="), this.a, "}");
    }
}
