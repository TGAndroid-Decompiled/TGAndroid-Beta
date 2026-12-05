package defpackage;

import java.io.Serializable;
public final class jl9 extends k08 implements Serializable {
    public final k08 a;

    public jl9(k08 k08Var) {
        this.a = k08Var;
    }

    @Override
    public final k08 a() {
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
        if (obj instanceof jl9) {
            return this.a.equals(((jl9) obj).a);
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
