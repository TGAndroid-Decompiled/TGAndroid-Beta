package defpackage;

import java.io.Serializable;
public final class e0e extends hzd implements Serializable {
    public final hzd a;

    public e0e(hzd hzdVar) {
        this.a = hzdVar;
    }

    @Override
    public final hzd a() {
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
        if (obj instanceof e0e) {
            return this.a.equals(((e0e) obj).a);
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
