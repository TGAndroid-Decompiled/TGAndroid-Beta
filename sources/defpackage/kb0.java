package defpackage;
public final class kb0 extends h03 {
    public final String a;

    public kb0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h03) {
            return this.a.equals(((kb0) ((h03) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return c50.k(new StringBuilder("User{identifier="), this.a, "}");
    }
}
