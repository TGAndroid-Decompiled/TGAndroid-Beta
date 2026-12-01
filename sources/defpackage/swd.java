package defpackage;

import java.io.Serializable;
public final class swd extends vvd implements Serializable {
    public final vvd a;

    public swd(vvd vvdVar) {
        this.a = vvdVar;
    }

    @Override
    public final vvd a() {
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
        if (obj instanceof swd) {
            return this.a.equals(((swd) obj).a);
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
