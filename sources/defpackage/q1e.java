package defpackage;

import java.io.Serializable;
public final class q1e extends s0e implements Serializable {
    public final s0e a;

    public q1e(s0e s0eVar) {
        this.a = s0eVar;
    }

    @Override
    public final s0e a() {
        return this.a;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        return this.a.compare(obj2, obj);
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q1e) {
            return this.a.equals(((q1e) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString().concat(".reverse()");
    }
}
