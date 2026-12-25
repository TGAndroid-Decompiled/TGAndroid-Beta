package defpackage;
public final class tm1 {
    public static final sm1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof tm1) {
            if (!this.a.equals(((tm1) obj).a)) {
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
        if (obj instanceof rm1) {
            return ((rm1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
