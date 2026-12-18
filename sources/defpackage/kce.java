package defpackage;

import java.io.Serializable;
public final class kce extends mbe implements Serializable {
    public final mbe a;

    public kce(mbe mbeVar) {
        this.a = mbeVar;
    }

    @Override
    public final mbe a() {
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
        if (obj instanceof kce) {
            return this.a.equals(((kce) obj).a);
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
