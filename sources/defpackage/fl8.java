package defpackage;
public final class fl8 {
    public final cn4 a;

    public fl8(cn4 cn4Var) {
        this.a = cn4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fl8)) {
            return false;
        }
        return this.a.equals(((fl8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
