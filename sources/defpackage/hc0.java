package defpackage;
public final class hc0 extends w43 {
    public final String a;

    public hc0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w43) {
            return this.a.equals(((hc0) ((w43) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return y50.k(new StringBuilder("User{identifier="), this.a, "}");
    }
}
