package defpackage;

import java.io.Serializable;
public final class hzd extends jyd implements Serializable {
    public final jyd a;

    public hzd(jyd jydVar) {
        this.a = jydVar;
    }

    @Override
    public final jyd a() {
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
        if (obj instanceof hzd) {
            return this.a.equals(((hzd) obj).a);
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
