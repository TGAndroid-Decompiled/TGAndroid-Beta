package defpackage;
public final class db0 extends ka4 {
    public final cb0 a;

    public db0(cb0 cb0Var) {
        this.a = cb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ka4) {
            return this.a.equals(((db0) ((ka4) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.a + "}";
    }
}
