package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class m61 extends l18 implements Serializable {
    public final nv4 a;
    public final l18 b;

    public m61(nv4 nv4Var, l18 l18Var) {
        this.a = nv4Var;
        this.b = l18Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        nv4 nv4Var = this.a;
        return this.b.compare(nv4Var.apply(obj), nv4Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof m61) {
                m61 m61Var = (m61) obj;
                if (this.a.equals(m61Var.a) && this.b.equals(m61Var.b)) {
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
