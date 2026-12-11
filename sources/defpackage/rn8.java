package defpackage;
public final class rn8 {
    public final sn4 a;

    public rn8(sn4 sn4Var) {
        this.a = sn4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rn8)) {
            return false;
        }
        return this.a.equals(((rn8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
