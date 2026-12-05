package defpackage;
public final class nm8 {
    public final nn4 a;

    public nm8(nn4 nn4Var) {
        this.a = nn4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nm8)) {
            return false;
        }
        return this.a.equals(((nm8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
