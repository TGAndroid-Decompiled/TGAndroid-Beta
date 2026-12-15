package defpackage;

import java.io.Serializable;
public final class a2e extends c1e implements Serializable {
    public final c1e a;

    public a2e(c1e c1eVar) {
        this.a = c1eVar;
    }

    @Override
    public final c1e a() {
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
        if (obj instanceof a2e) {
            return this.a.equals(((a2e) obj).a);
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
