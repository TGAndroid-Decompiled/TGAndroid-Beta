package defpackage;
public final class ok8 {
    public final km4 a;

    public ok8(km4 km4Var) {
        this.a = km4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ok8)) {
            return false;
        }
        return this.a.equals(((ok8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
