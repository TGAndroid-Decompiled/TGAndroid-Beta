package defpackage;

import java.io.Serializable;
public final class lh9 extends jw7 implements Serializable {
    public final jw7 a;

    public lh9(jw7 jw7Var) {
        this.a = jw7Var;
    }

    @Override
    public final jw7 a() {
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
        if (obj instanceof lh9) {
            return this.a.equals(((lh9) obj).a);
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
