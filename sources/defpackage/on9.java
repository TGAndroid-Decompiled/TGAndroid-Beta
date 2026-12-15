package defpackage;

import java.io.Serializable;
public final class on9 extends s28 implements Serializable {
    public final s28 a;

    public on9(s28 s28Var) {
        this.a = s28Var;
    }

    @Override
    public final s28 a() {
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
        if (obj instanceof on9) {
            return this.a.equals(((on9) obj).a);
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
