package defpackage;
public final class va0 extends g23 {
    public final String a;

    public va0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g23) {
            return this.a.equals(((va0) ((g23) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return k10.k(new StringBuilder("User{identifier="), this.a, "}");
    }
}
