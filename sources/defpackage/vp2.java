package defpackage;

import java.io.Serializable;
public final class vp2 extends aw7 implements Serializable {
    public final o03 a;

    public vp2(o03 o03Var) {
        this.a = o03Var;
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
        if ((obj instanceof vp2) && this.a == ((vp2) obj).a) {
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
