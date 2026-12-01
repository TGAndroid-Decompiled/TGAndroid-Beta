package defpackage;

import java.lang.ref.WeakReference;
public final class qae extends WeakReference {
    public final int a;

    public qae(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == qae.class) {
            if (this == obj) {
                return true;
            }
            qae qaeVar = (qae) obj;
            if (this.a == qaeVar.a && get() == qaeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
