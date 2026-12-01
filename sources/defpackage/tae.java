package defpackage;

import java.lang.ref.WeakReference;
public final class tae extends WeakReference {
    public final int a;

    public tae(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == tae.class) {
            if (this == obj) {
                return true;
            }
            tae taeVar = (tae) obj;
            if (this.a == taeVar.a && get() == taeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
