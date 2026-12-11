package defpackage;

import java.io.Serializable;
public final class gm9 extends l18 implements Serializable {
    public final l18 a;

    public gm9(l18 l18Var) {
        this.a = l18Var;
    }

    @Override
    public final l18 a() {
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
        if (obj instanceof gm9) {
            return this.a.equals(((gm9) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.a.hashCode();
    }

    public final String toString() {
        return this.a + ".reverse()";
    }
}
