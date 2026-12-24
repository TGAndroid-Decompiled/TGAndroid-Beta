package defpackage;

import java.io.Serializable;
public final class tv9 implements Serializable {
    public final Throwable a;

    public tv9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tv9) {
            if (q46.a(this.a, ((tv9) obj).a)) {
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
