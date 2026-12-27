package defpackage;
public final class nc0 extends if4 {
    public final mc0 a;

    public nc0(mc0 mc0Var) {
        this.a = mc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof if4) {
            return this.a.equals(((nc0) ((if4) obj)).a);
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
