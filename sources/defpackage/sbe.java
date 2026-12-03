package defpackage;

import java.lang.ref.WeakReference;
public final class sbe extends WeakReference {
    public final int a;

    public sbe(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == sbe.class) {
            if (this == obj) {
                return true;
            }
            sbe sbeVar = (sbe) obj;
            if (this.a == sbeVar.a && get() == sbeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
