package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class g81 extends ua8 implements Serializable {
    public final m15 a;
    public final ua8 b;

    public g81(m15 m15Var, ua8 ua8Var) {
        this.a = m15Var;
        this.b = ua8Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        m15 m15Var = this.a;
        return this.b.compare(m15Var.apply(obj), m15Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof g81) {
                g81 g81Var = (g81) obj;
                if (this.a.equals(g81Var.a) && this.b.equals(g81Var.b)) {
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
