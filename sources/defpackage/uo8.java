package defpackage;
public final class uo8 {
    public final ho4 a;

    public uo8(ho4 ho4Var) {
        this.a = ho4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uo8)) {
            return false;
        }
        return this.a.equals(((uo8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
