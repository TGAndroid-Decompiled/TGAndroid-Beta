package defpackage;

import java.io.Serializable;
public final class ck9 extends bz7 implements Serializable {
    public final bz7 a;

    public ck9(bz7 bz7Var) {
        this.a = bz7Var;
    }

    @Override
    public final bz7 a() {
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
        if (obj instanceof ck9) {
            return this.a.equals(((ck9) obj).a);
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
