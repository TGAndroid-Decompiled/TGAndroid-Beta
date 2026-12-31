package defpackage;
public final class sb0 extends s94 {
    public final rb0 a;

    public sb0(rb0 rb0Var) {
        this.a = rb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s94) {
            return this.a.equals(((sb0) ((s94) obj)).a);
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
