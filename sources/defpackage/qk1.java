package defpackage;
public final class qk1 {
    public static final pk1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof qk1) {
            if (!this.a.equals(((qk1) obj).a)) {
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
        if (obj instanceof ok1) {
            return ((ok1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
