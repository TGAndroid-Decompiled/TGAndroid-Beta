package defpackage;
public final class pb0 extends v13 {
    public final String a;

    public pb0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v13) {
            return this.a.equals(((pb0) ((v13) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return h50.k(new StringBuilder("User{identifier="), this.a, "}");
    }
}
