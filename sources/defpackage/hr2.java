package defpackage;

import java.io.Serializable;
public final class hr2 extends r08 implements Serializable {
    public final g23 a;

    public hr2(g23 g23Var) {
        this.a = g23Var;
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
        if ((obj instanceof hr2) && this.a == ((hr2) obj).a) {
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
