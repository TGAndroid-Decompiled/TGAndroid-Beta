package defpackage;

import java.io.Serializable;
public final class fw9 extends ua8 implements Serializable {
    public final ua8 a;

    public fw9(ua8 ua8Var) {
        this.a = ua8Var;
    }

    @Override
    public final ua8 a() {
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
        if (obj instanceof fw9) {
            return this.a.equals(((fw9) obj).a);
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
