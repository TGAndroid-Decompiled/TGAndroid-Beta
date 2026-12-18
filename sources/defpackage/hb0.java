package defpackage;
public final class hb0 extends v33 {
    public final String a;

    public hb0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v33) {
            return this.a.equals(((hb0) ((v33) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return y40.k(new StringBuilder("User{identifier="), this.a, "}");
    }
}
