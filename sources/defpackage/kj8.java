package defpackage;
public final class kj8 {
    public final ml4 a;

    public kj8(ml4 ml4Var) {
        this.a = ml4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kj8)) {
            return false;
        }
        return this.a.equals(((kj8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
