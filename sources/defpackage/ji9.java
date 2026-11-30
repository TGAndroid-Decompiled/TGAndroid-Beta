package defpackage;

import java.io.Serializable;
public final class ji9 extends hx7 implements Serializable {
    public final hx7 a;

    public ji9(hx7 hx7Var) {
        this.a = hx7Var;
    }

    @Override
    public final hx7 a() {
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
        if (obj instanceof ji9) {
            return this.a.equals(((ji9) obj).a);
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
