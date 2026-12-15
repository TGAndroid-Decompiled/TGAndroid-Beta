package defpackage;

import java.lang.ref.WeakReference;
public final class rfe extends WeakReference {
    public final int a;

    public rfe(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == rfe.class) {
            if (this == obj) {
                return true;
            }
            rfe rfeVar = (rfe) obj;
            if (this.a == rfeVar.a && get() == rfeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
