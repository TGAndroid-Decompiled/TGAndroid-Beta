package defpackage;
public final class fl1 {
    public static final el1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof fl1) {
            if (!this.a.equals(((fl1) obj).a)) {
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
        if (obj instanceof dl1) {
            return ((dl1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
