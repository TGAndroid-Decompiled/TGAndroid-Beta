package defpackage;
public final class va0 extends g94 {
    public final ua0 a;

    public va0(ua0 ua0Var) {
        this.a = ua0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g94) {
            return this.a.equals(((va0) ((g94) obj)).a);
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
