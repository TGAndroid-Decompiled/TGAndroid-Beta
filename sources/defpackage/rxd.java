package defpackage;

import java.io.Serializable;
public final class rxd extends twd implements Serializable {
    public final twd a;

    public rxd(twd twdVar) {
        this.a = twdVar;
    }

    @Override
    public final twd a() {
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
        if (obj instanceof rxd) {
            return this.a.equals(((rxd) obj).a);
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
