package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class m61 extends w18 implements Serializable {
    public final pv4 a;
    public final w18 b;

    public m61(pv4 pv4Var, w18 w18Var) {
        this.a = pv4Var;
        this.b = w18Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        pv4 pv4Var = this.a;
        return this.b.compare(pv4Var.apply(obj), pv4Var.apply(obj2));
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
