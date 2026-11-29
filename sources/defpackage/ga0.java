package defpackage;
public final class ga0 extends z03 {
    public final String a;

    public ga0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z03) {
            return this.a.equals(((ga0) ((z03) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return b10.k(new StringBuilder("Log{content="), this.a, "}");
    }
}
