package defpackage;
public final class dk1 {
    public static final ck1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof dk1) {
            if (!this.a.equals(((dk1) obj).a)) {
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
        if (obj instanceof bk1) {
            return ((bk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
