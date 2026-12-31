package defpackage;
public final class db0 extends b03 {
    public final String a;

    public db0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b03) {
            return this.a.equals(((db0) ((b03) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return c50.k(new StringBuilder("Log{content="), this.a, "}");
    }
}
