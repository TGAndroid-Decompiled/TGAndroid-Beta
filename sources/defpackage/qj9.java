package defpackage;

import java.io.Serializable;
public final class qj9 implements Serializable {
    public final Throwable a;

    public qj9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qj9) {
            if (ov5.a(this.a, ((qj9) obj).a)) {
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
