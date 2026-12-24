package defpackage;

import java.lang.ref.WeakReference;
public final class oje extends WeakReference {
    public final int a;

    public oje(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == oje.class) {
            if (this == obj) {
                return true;
            }
            oje ojeVar = (oje) obj;
            if (this.a == ojeVar.a && get() == ojeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
