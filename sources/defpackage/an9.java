package defpackage;

import java.io.Serializable;
public final class an9 implements Serializable {
    public final Throwable a;

    public an9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof an9) {
            if (dy5.a(this.a, ((an9) obj).a)) {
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
