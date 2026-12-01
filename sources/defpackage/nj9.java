package defpackage;

import java.io.Serializable;
public final class nj9 extends ly7 implements Serializable {
    public final ly7 a;

    public nj9(ly7 ly7Var) {
        this.a = ly7Var;
    }

    @Override
    public final ly7 a() {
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
        if (obj instanceof nj9) {
            return this.a.equals(((nj9) obj).a);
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
