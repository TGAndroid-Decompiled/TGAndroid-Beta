package defpackage;
public final class sa0 extends ea4 {
    public final ra0 a;

    public sa0(ra0 ra0Var) {
        this.a = ra0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ea4) {
            return this.a.equals(((sa0) ((ea4) obj)).a);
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
