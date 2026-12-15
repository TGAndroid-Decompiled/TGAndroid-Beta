package defpackage;

import java.io.Serializable;
public final class kn9 extends n28 implements Serializable {
    public final n28 a;

    public kn9(n28 n28Var) {
        this.a = n28Var;
    }

    @Override
    public final n28 a() {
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
        if (obj instanceof kn9) {
            return this.a.equals(((kn9) obj).a);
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
