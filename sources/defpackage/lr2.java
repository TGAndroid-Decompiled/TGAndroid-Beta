package defpackage;

import java.io.Serializable;
public final class lr2 extends l18 implements Serializable {
    public final j23 a;

    public lr2(j23 j23Var) {
        this.a = j23Var;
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
        if ((obj instanceof lr2) && this.a == ((lr2) obj).a) {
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
