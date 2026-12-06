package defpackage;
public final class qa0 extends b23 {
    public final String a;

    public qa0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b23) {
            return this.a.equals(((qa0) ((b23) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return f10.k(new StringBuilder("User{identifier="), this.a, "}");
    }
}
