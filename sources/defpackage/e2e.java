package defpackage;

import java.io.Serializable;
public final class e2e extends g1e implements Serializable {
    public final g1e a;

    public e2e(g1e g1eVar) {
        this.a = g1eVar;
    }

    @Override
    public final g1e a() {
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
        if (obj instanceof e2e) {
            return this.a.equals(((e2e) obj).a);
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
