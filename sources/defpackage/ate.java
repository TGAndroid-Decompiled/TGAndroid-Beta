package defpackage;

import java.lang.ref.WeakReference;
public final class ate extends WeakReference {
    public final int a;

    public ate(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == ate.class) {
            if (this == obj) {
                return true;
            }
            ate ateVar = (ate) obj;
            if (this.a == ateVar.a && get() == ateVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
