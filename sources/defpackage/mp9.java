package defpackage;

import java.io.Serializable;
public final class mp9 extends h48 implements Serializable {
    public final h48 a;

    public mp9(h48 h48Var) {
        this.a = h48Var;
    }

    @Override
    public final h48 a() {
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
        if (obj instanceof mp9) {
            return this.a.equals(((mp9) obj).a);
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
