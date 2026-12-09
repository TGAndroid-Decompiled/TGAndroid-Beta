package defpackage;
public final class db0 extends la4 {
    public final cb0 a;

    public db0(cb0 cb0Var) {
        this.a = cb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof la4) {
            return this.a.equals(((db0) ((la4) obj)).a);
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
