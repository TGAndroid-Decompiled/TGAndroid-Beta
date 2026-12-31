package defpackage;

import java.io.Serializable;
public final class oi9 implements Serializable {
    public final Throwable a;

    public oi9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oi9) {
            if (lv5.a(this.a, ((oi9) obj).a)) {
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
