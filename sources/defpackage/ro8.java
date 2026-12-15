package defpackage;
public final class ro8 {
    public final fo4 a;

    public ro8(fo4 fo4Var) {
        this.a = fo4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ro8)) {
            return false;
        }
        return this.a.equals(((ro8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
