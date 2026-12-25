package defpackage;

import java.io.Serializable;
public final class fv9 extends x98 implements Serializable {
    public final x98 a;

    public fv9(x98 x98Var) {
        this.a = x98Var;
    }

    @Override
    public final x98 a() {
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
        if (obj instanceof fv9) {
            return this.a.equals(((fv9) obj).a);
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
