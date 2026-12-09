package defpackage;

import java.io.Serializable;
public final class om9 extends w18 implements Serializable {
    public final w18 a;

    public om9(w18 w18Var) {
        this.a = w18Var;
    }

    @Override
    public final w18 a() {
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
        if (obj instanceof om9) {
            return this.a.equals(((om9) obj).a);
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
