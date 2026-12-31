package defpackage;

import java.io.Serializable;
public final class aj9 extends g08 implements Serializable {
    public final g08 a;

    public aj9(g08 g08Var) {
        this.a = g08Var;
    }

    @Override
    public final g08 a() {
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
        if (obj instanceof aj9) {
            return this.a.equals(((aj9) obj).a);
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
