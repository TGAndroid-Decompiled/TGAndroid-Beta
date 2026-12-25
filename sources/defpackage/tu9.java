package defpackage;

import java.io.Serializable;
public final class tu9 implements Serializable {
    public final Throwable a;

    public tu9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tu9) {
            if (n46.a(this.a, ((tu9) obj).a)) {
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
