package defpackage;
public final class ci8 {
    public final hl4 a;

    public ci8(hl4 hl4Var) {
        this.a = hl4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci8)) {
            return false;
        }
        return this.a.equals(((ci8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
