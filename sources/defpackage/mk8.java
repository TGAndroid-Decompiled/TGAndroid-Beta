package defpackage;
public final class mk8 {
    public final jm4 a;

    public mk8(jm4 jm4Var) {
        this.a = jm4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mk8)) {
            return false;
        }
        return this.a.equals(((mk8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
