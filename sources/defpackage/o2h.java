package defpackage;

import java.lang.ref.WeakReference;
public final class o2h extends WeakReference {
    public final int a;

    public o2h(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == o2h.class) {
            if (this == obj) {
                return true;
            }
            o2h o2hVar = (o2h) obj;
            if (this.a == o2hVar.a && get() == o2hVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
