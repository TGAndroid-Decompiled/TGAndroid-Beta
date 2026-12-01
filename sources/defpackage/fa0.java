package defpackage;
public final class fa0 extends k94 {
    public final ea0 a;

    public fa0(ea0 ea0Var) {
        this.a = ea0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k94) {
            return this.a.equals(((fa0) ((k94) obj)).a);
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
