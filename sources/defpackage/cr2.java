package defpackage;

import java.io.Serializable;
public final class cr2 extends bz7 implements Serializable {
    public final b23 a;

    public cr2(b23 b23Var) {
        this.a = b23Var;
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
        if ((obj instanceof cr2) && this.a == ((cr2) obj).a) {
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
