package defpackage;
public final class eq8 {
    public final dp4 a;

    public eq8(dp4 dp4Var) {
        this.a = dp4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eq8)) {
            return false;
        }
        return this.a.equals(((eq8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
