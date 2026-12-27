package defpackage;

import java.io.Serializable;
public final class aw9 extends qa8 implements Serializable {
    public final qa8 a;

    public aw9(qa8 qa8Var) {
        this.a = qa8Var;
    }

    @Override
    public final qa8 a() {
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
        if (obj instanceof aw9) {
            return this.a.equals(((aw9) obj).a);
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
