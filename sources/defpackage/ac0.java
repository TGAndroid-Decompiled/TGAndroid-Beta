package defpackage;
public final class ac0 extends q43 {
    public final String a;

    public ac0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q43) {
            return this.a.equals(((ac0) ((q43) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return y50.k(new StringBuilder("Log{content="), this.a, "}");
    }
}
