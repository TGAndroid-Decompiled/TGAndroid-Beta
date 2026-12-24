package defpackage;

import java.io.Serializable;
public final class ap9 implements Serializable {
    public final Throwable a;

    public ap9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ap9) {
            if (ry5.a(this.a, ((ap9) obj).a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.a + ')';
    }
}
