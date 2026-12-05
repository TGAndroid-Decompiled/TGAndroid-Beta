package defpackage;

import java.lang.ref.WeakReference;
public final class ide extends WeakReference {
    public final int a;

    public ide(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == ide.class) {
            if (this == obj) {
                return true;
            }
            ide ideVar = (ide) obj;
            if (this.a == ideVar.a && get() == ideVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
