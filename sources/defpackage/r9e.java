package defpackage;

import java.lang.ref.WeakReference;
public final class r9e extends WeakReference {
    public final int a;

    public r9e(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == r9e.class) {
            if (this == obj) {
                return true;
            }
            r9e r9eVar = (r9e) obj;
            if (this.a == r9eVar.a && get() == r9eVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
