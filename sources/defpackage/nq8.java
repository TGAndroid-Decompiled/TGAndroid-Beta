package defpackage;
public final class nq8 {
    public final go4 a;

    public nq8(go4 go4Var) {
        this.a = go4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nq8)) {
            return false;
        }
        return this.a.equals(((nq8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
