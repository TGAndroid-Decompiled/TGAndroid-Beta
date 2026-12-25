package defpackage;
public final class pc0 extends nf4 {
    public final oc0 a;

    public pc0(oc0 oc0Var) {
        this.a = oc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nf4) {
            return this.a.equals(((pc0) ((nf4) obj)).a);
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
