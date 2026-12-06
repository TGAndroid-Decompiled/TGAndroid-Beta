package defpackage;
public final class um8 {
    public final on4 a;

    public um8(on4 on4Var) {
        this.a = on4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof um8)) {
            return false;
        }
        return this.a.equals(((um8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
