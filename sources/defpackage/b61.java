package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class b61 extends bz7 implements Serializable {
    public final vu4 a;
    public final bz7 b;

    public b61(vu4 vu4Var, bz7 bz7Var) {
        this.a = vu4Var;
        this.b = bz7Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        vu4 vu4Var = this.a;
        return this.b.compare(vu4Var.apply(obj), vu4Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof b61) {
                b61 b61Var = (b61) obj;
                if (this.a.equals(b61Var.a) && this.b.equals(b61Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
