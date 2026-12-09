package defpackage;

import java.io.Serializable;
public final class cm9 implements Serializable {
    public final Throwable a;

    public cm9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cm9) {
            if (hx5.a(this.a, ((cm9) obj).a)) {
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
