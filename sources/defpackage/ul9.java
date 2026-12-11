package defpackage;

import java.io.Serializable;
public final class ul9 implements Serializable {
    public final Throwable a;

    public ul9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ul9) {
            if (fx5.a(this.a, ((ul9) obj).a)) {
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
