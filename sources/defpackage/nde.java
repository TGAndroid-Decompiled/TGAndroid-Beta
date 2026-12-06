package defpackage;

import java.lang.ref.WeakReference;
public final class nde extends WeakReference {
    public final int a;

    public nde(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == nde.class) {
            if (this == obj) {
                return true;
            }
            nde ndeVar = (nde) obj;
            if (this.a == ndeVar.a && get() == ndeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
