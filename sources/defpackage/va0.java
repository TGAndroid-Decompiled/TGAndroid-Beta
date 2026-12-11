package defpackage;
public final class va0 extends e23 {
    public final String a;

    public va0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e23) {
            return this.a.equals(((va0) ((e23) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return j10.k(new StringBuilder("User{identifier="), this.a, "}");
    }
}
