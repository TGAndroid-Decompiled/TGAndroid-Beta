package defpackage;

import java.io.Serializable;
public final class c2e extends e1e implements Serializable {
    public final e1e a;

    public c2e(e1e e1eVar) {
        this.a = e1eVar;
    }

    @Override
    public final e1e a() {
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
        if (obj instanceof c2e) {
            return this.a.equals(((c2e) obj).a);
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
