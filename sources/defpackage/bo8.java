package defpackage;
public final class bo8 {
    public final tn4 a;

    public bo8(tn4 tn4Var) {
        this.a = tn4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bo8)) {
            return false;
        }
        return this.a.equals(((bo8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
