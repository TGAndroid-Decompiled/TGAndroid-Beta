package defpackage;

import java.io.Serializable;
public final class isg extends krg implements Serializable {
    public final krg a;

    public isg(krg krgVar) {
        this.a = krgVar;
    }

    @Override
    public final krg a() {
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
        if (obj instanceof isg) {
            return this.a.equals(((isg) obj).a);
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
