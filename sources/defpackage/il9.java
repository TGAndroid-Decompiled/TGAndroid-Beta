package defpackage;

import java.io.Serializable;
public final class il9 implements Serializable {
    public final Throwable a;

    public il9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof il9) {
            if (dw5.a(this.a, ((il9) obj).a)) {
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
