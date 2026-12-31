package defpackage;
public final class kl8 {
    public final rm4 a;

    public kl8(rm4 rm4Var) {
        this.a = rm4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kl8)) {
            return false;
        }
        return this.a.equals(((kl8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
