package defpackage;

import java.io.Serializable;
public final class kj9 extends iy7 implements Serializable {
    public final iy7 a;

    public kj9(iy7 iy7Var) {
        this.a = iy7Var;
    }

    @Override
    public final iy7 a() {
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
        if (obj instanceof kj9) {
            return this.a.equals(((kj9) obj).a);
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
