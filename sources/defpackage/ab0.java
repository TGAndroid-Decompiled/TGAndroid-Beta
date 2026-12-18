package defpackage;
public final class ab0 extends p33 {
    public final String a;

    public ab0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p33) {
            return this.a.equals(((ab0) ((p33) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return y40.k(new StringBuilder("Log{content="), this.a, "}");
    }
}
