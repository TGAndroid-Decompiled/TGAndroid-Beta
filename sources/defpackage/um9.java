package defpackage;

import java.io.Serializable;
public final class um9 extends z28 implements Serializable {
    public final z28 a;

    public um9(z28 z28Var) {
        this.a = z28Var;
    }

    @Override
    public final z28 a() {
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
        if (obj instanceof um9) {
            return this.a.equals(((um9) obj).a);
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
