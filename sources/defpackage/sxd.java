package defpackage;

import java.io.Serializable;
public final class sxd extends uwd implements Serializable {
    public final uwd a;

    public sxd(uwd uwdVar) {
        this.a = uwdVar;
    }

    @Override
    public final uwd a() {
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
        if (obj instanceof sxd) {
            return this.a.equals(((sxd) obj).a);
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
