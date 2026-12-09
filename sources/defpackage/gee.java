package defpackage;

import java.lang.ref.WeakReference;
public final class gee extends WeakReference {
    public final int a;

    public gee(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == gee.class) {
            if (this == obj) {
                return true;
            }
            gee geeVar = (gee) obj;
            if (this.a == geeVar.a && get() == geeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
