package defpackage;
public final class bl1 {
    public static final al1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof bl1) {
            if (!this.a.equals(((bl1) obj).a)) {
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
        if (obj instanceof zk1) {
            return ((zk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
