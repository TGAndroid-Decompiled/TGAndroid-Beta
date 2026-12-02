package defpackage;

import java.io.Serializable;
public final class rj9 implements Serializable {
    public final Throwable a;

    public rj9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rj9) {
            if (pv5.a(this.a, ((rj9) obj).a)) {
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
