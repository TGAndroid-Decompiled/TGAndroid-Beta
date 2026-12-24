package defpackage;
public final class vm1 {
    public static final um1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof vm1) {
            if (!this.a.equals(((vm1) obj).a)) {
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
        if (obj instanceof tm1) {
            return ((tm1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
