package defpackage;

import java.io.Serializable;
public final class rwd extends uvd implements Serializable {
    public final uvd a;

    public rwd(uvd uvdVar) {
        this.a = uvdVar;
    }

    @Override
    public final uvd a() {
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
        if (obj instanceof rwd) {
            return this.a.equals(((rwd) obj).a);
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
