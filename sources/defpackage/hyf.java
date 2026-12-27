package defpackage;

import java.io.Serializable;
public final class hyf extends jxf implements Serializable {
    public final jxf a;

    public hyf(jxf jxfVar) {
        this.a = jxfVar;
    }

    @Override
    public final jxf a() {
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
        if (obj instanceof hyf) {
            return this.a.equals(((hyf) obj).a);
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
