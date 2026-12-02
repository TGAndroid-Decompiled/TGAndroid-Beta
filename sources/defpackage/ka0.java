package defpackage;
public final class ka0 extends w13 {
    public final String a;

    public ka0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w13) {
            return this.a.equals(((ka0) ((w13) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return z00.k(new StringBuilder("User{identifier="), this.a, "}");
    }
}
