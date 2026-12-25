package defpackage;
public final class bw8 {
    public final ft4 a;

    public bw8(ft4 ft4Var) {
        this.a = ft4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bw8)) {
            return false;
        }
        return this.a.equals(((bw8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
