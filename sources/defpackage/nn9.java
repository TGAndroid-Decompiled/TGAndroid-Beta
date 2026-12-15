package defpackage;

import java.io.Serializable;
public final class nn9 extends r28 implements Serializable {
    public final r28 a;

    public nn9(r28 r28Var) {
        this.a = r28Var;
    }

    @Override
    public final r28 a() {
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
        if (obj instanceof nn9) {
            return this.a.equals(((nn9) obj).a);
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
