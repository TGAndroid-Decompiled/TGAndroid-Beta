package defpackage;

import java.io.Serializable;
public final class dm9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof cm9) {
            return ((cm9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dm9) {
            if (!hx5.a(this.a, ((dm9) obj).a)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof cm9) {
            return ((cm9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
