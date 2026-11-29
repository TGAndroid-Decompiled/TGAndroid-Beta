package defpackage;

import java.io.Serializable;
public final class ah9 implements Serializable {
    public final Throwable a;

    public ah9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ah9) {
            if (pt5.a(this.a, ((ah9) obj).a)) {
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
