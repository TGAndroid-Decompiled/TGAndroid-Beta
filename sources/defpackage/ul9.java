package defpackage;

import java.io.Serializable;
public final class ul9 extends r08 implements Serializable {
    public final r08 a;

    public ul9(r08 r08Var) {
        this.a = r08Var;
    }

    @Override
    public final r08 a() {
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
        if (obj instanceof ul9) {
            return this.a.equals(((ul9) obj).a);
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
