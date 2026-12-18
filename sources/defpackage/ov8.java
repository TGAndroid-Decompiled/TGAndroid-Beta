package defpackage;
public final class ov8 {
    public final bs4 a;

    public ov8(bs4 bs4Var) {
        this.a = bs4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ov8)) {
            return false;
        }
        return this.a.equals(((ov8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
