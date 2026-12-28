package defpackage;
public final class el1 {
    public static final dl1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof el1) {
            if (!this.a.equals(((el1) obj).a)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof cl1) {
            return ((cl1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
