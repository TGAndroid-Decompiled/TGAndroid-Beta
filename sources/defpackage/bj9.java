package defpackage;

import java.io.Serializable;
public final class bj9 implements Serializable {
    public final Throwable a;

    public bj9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bj9) {
            if (uu5.a(this.a, ((bj9) obj).a)) {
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
