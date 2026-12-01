package defpackage;
public final class q90 extends x03 {
    public final String a;

    public q90(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x03) {
            return this.a.equals(((q90) ((x03) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return m00.k(new StringBuilder("Log{content="), this.a, "}");
    }
}
