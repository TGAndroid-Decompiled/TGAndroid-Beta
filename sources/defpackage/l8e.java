package defpackage;

import java.lang.ref.WeakReference;
public final class l8e extends WeakReference {
    public final int a;

    public l8e(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == l8e.class) {
            if (this == obj) {
                return true;
            }
            l8e l8eVar = (l8e) obj;
            if (this.a == l8eVar.a && get() == l8eVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
