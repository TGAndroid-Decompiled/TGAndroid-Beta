package defpackage;
public final class eb0 extends ab4 {
    public final db0 a;

    public eb0(db0 db0Var) {
        this.a = db0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ab4) {
            return this.a.equals(((eb0) ((ab4) obj)).a);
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
