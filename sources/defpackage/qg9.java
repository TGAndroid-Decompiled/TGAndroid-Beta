package defpackage;

import java.io.Serializable;
public final class qg9 implements Serializable {
    public final Throwable a;

    public qg9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qg9) {
            if (us5.a(this.a, ((qg9) obj).a)) {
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
