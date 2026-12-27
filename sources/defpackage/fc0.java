package defpackage;
public final class fc0 extends q43 {
    public final String a;

    public fc0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q43) {
            return this.a.equals(((fc0) ((q43) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return w50.k(new StringBuilder("User{identifier="), this.a, "}");
    }
}
