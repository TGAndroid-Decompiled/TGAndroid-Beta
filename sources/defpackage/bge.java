package defpackage;

import java.lang.ref.WeakReference;
public final class bge extends WeakReference {
    public final int a;

    public bge(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == bge.class) {
            if (this == obj) {
                return true;
            }
            bge bgeVar = (bge) obj;
            if (this.a == bgeVar.a && get() == bgeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
