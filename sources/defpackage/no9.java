package defpackage;

import java.io.Serializable;
public final class no9 extends q48 implements Serializable {
    public final q48 a;

    public no9(q48 q48Var) {
        this.a = q48Var;
    }

    @Override
    public final q48 a() {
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
        if (obj instanceof no9) {
            return this.a.equals(((no9) obj).a);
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
