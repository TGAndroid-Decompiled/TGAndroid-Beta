package defpackage;
public final class pb0 extends le4 {
    public final ob0 a;

    public pb0(ob0 ob0Var) {
        this.a = ob0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof le4) {
            return this.a.equals(((pb0) ((le4) obj)).a);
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
