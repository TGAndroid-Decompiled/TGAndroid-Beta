package defpackage;

import java.io.Serializable;
public final class mr2 extends w18 implements Serializable {
    public final l23 a;

    public mr2(l23 l23Var) {
        this.a = l23Var;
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
        if ((obj instanceof mr2) && this.a == ((mr2) obj).a) {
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
