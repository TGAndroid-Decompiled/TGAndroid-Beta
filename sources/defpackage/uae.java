package defpackage;

import java.lang.ref.WeakReference;
public final class uae extends WeakReference {
    public final int a;

    public uae(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == uae.class) {
            if (this == obj) {
                return true;
            }
            uae uaeVar = (uae) obj;
            if (this.a == uaeVar.a && get() == uaeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
