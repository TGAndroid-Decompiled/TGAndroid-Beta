package defpackage;

import java.lang.ref.WeakReference;
public final class lqe extends WeakReference {
    public final int a;

    public lqe(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == lqe.class) {
            if (this == obj) {
                return true;
            }
            lqe lqeVar = (lqe) obj;
            if (this.a == lqeVar.a && get() == lqeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
