package defpackage;

import java.lang.ref.WeakReference;
public final class i6h extends WeakReference {
    public final int a;

    public i6h(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == i6h.class) {
            if (this == obj) {
                return true;
            }
            i6h i6hVar = (i6h) obj;
            if (this.a == i6hVar.a && get() == i6hVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
