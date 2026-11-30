package defpackage;

import java.io.Serializable;
public final class ch9 extends aw7 implements Serializable {
    public final aw7 a;

    public ch9(aw7 aw7Var) {
        this.a = aw7Var;
    }

    @Override
    public final aw7 a() {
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
        if (obj instanceof ch9) {
            return this.a.equals(((ch9) obj).a);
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
