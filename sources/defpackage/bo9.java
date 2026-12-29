package defpackage;

import java.io.Serializable;
public final class bo9 implements Serializable {
    public final Throwable a;

    public bo9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bo9) {
            if (vy5.a(this.a, ((bo9) obj).a)) {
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
