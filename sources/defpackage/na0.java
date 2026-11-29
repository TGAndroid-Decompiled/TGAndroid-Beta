package defpackage;
public final class na0 extends f13 {
    public final String a;

    public na0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f13) {
            return this.a.equals(((na0) ((f13) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return b10.k(new StringBuilder("User{identifier="), this.a, "}");
    }
}
