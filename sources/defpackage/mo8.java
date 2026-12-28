package defpackage;
public final class mo8 {
    public final cp4 a;

    public mo8(cp4 cp4Var) {
        this.a = cp4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mo8)) {
            return false;
        }
        return this.a.equals(((mo8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
