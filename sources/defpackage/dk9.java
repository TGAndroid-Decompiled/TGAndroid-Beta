package defpackage;

import java.io.Serializable;
public final class dk9 extends cz7 implements Serializable {
    public final cz7 a;

    public dk9(cz7 cz7Var) {
        this.a = cz7Var;
    }

    @Override
    public final cz7 a() {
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
        if (obj instanceof dk9) {
            return this.a.equals(((dk9) obj).a);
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
