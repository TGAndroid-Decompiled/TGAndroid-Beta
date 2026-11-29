package defpackage;
public final class li8 {
    public final pl4 a;

    public li8(pl4 pl4Var) {
        this.a = pl4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof li8)) {
            return false;
        }
        return this.a.equals(((li8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
