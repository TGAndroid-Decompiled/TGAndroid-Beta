package defpackage;

import java.io.Serializable;
public final class sde extends tce implements Serializable {
    public final tce a;

    public sde(tce tceVar) {
        this.a = tceVar;
    }

    @Override
    public final tce a() {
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
        if (obj instanceof sde) {
            return this.a.equals(((sde) obj).a);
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
