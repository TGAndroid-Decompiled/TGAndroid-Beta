package defpackage;
public final class gl8 {
    public final dn4 a;

    public gl8(dn4 dn4Var) {
        this.a = dn4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gl8)) {
            return false;
        }
        return this.a.equals(((gl8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
