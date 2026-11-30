package defpackage;

import java.io.Serializable;
public final class ovd extends qud implements Serializable {
    public final qud a;

    public ovd(qud qudVar) {
        this.a = qudVar;
    }

    @Override
    public final qud a() {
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
        if (obj instanceof ovd) {
            return this.a.equals(((ovd) obj).a);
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
