package defpackage;
public final class bx8 {
    public final ht4 a;

    public bx8(ht4 ht4Var) {
        this.a = ht4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bx8)) {
            return false;
        }
        return this.a.equals(((bx8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
