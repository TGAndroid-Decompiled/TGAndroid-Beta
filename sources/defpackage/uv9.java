package defpackage;

import java.io.Serializable;
public final class uv9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof tv9) {
            return ((tv9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uv9) {
            if (!q46.a(this.a, ((uv9) obj).a)) {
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
        if (obj instanceof tv9) {
            return ((tv9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
