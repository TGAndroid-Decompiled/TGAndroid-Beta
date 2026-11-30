package defpackage;
public final class n90 extends k03 {
    public final String a;

    public n90(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k03) {
            return this.a.equals(((n90) ((k03) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return b00.k(new StringBuilder("User{identifier="), this.a, "}");
    }
}
