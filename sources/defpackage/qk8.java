package defpackage;
public final class qk8 {
    public final jm4 a;

    public qk8(jm4 jm4Var) {
        this.a = jm4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qk8)) {
            return false;
        }
        return this.a.equals(((qk8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
