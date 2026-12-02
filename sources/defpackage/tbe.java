package defpackage;

import java.lang.ref.WeakReference;
public final class tbe extends WeakReference {
    public final int a;

    public tbe(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == tbe.class) {
            if (this == obj) {
                return true;
            }
            tbe tbeVar = (tbe) obj;
            if (this.a == tbeVar.a && get() == tbeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
