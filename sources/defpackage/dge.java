package defpackage;

import java.lang.ref.WeakReference;
public final class dge extends WeakReference {
    public final int a;

    public dge(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == dge.class) {
            if (this == obj) {
                return true;
            }
            dge dgeVar = (dge) obj;
            if (this.a == dgeVar.a && get() == dgeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
