package defpackage;

import java.lang.ref.WeakReference;
public final class rre extends WeakReference {
    public final int a;

    public rre(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == rre.class) {
            if (this == obj) {
                return true;
            }
            rre rreVar = (rre) obj;
            if (this.a == rreVar.a && get() == rreVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
