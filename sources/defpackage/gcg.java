package defpackage;

import java.lang.ref.WeakReference;
public final class gcg extends WeakReference {
    public final int a;

    public gcg(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == gcg.class) {
            if (this == obj) {
                return true;
            }
            gcg gcgVar = (gcg) obj;
            if (this.a == gcgVar.a && get() == gcgVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
