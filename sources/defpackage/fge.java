package defpackage;

import java.lang.ref.WeakReference;
public final class fge extends WeakReference {
    public final int a;

    public fge(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == fge.class) {
            if (this == obj) {
                return true;
            }
            fge fgeVar = (fge) obj;
            if (this.a == fgeVar.a && get() == fgeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
