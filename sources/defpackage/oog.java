package defpackage;

import java.io.Serializable;
public final class oog extends qng implements Serializable {
    public final qng a;

    public oog(qng qngVar) {
        this.a = qngVar;
    }

    @Override
    public final qng a() {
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
        if (obj instanceof oog) {
            return this.a.equals(((oog) obj).a);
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
