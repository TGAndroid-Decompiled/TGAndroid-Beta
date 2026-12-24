package defpackage;

import java.io.Serializable;
public final class n5e extends q4e implements Serializable {
    public final q4e a;

    public n5e(q4e q4eVar) {
        this.a = q4eVar;
    }

    @Override
    public final q4e a() {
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
        if (obj instanceof n5e) {
            return this.a.equals(((n5e) obj).a);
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
