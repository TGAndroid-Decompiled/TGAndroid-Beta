package defpackage;

import java.io.Serializable;
public final class bfe extends cee implements Serializable {
    public final cee a;

    public bfe(cee ceeVar) {
        this.a = ceeVar;
    }

    @Override
    public final cee a() {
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
        if (obj instanceof bfe) {
            return this.a.equals(((bfe) obj).a);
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
