package defpackage;

import java.io.Serializable;
public final class pq2 extends iy7 implements Serializable {
    public final i13 a;

    public pq2(i13 i13Var) {
        this.a = i13Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        return this.a.compare(obj, obj2);
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof pq2) && this.a == ((pq2) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
