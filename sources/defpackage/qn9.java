package defpackage;

import java.io.Serializable;
public final class qn9 extends v28 implements Serializable {
    public final v28 a;

    public qn9(v28 v28Var) {
        this.a = v28Var;
    }

    @Override
    public final v28 a() {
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
        if (obj instanceof qn9) {
            return this.a.equals(((qn9) obj).a);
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
