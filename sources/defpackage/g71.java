package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class g71 extends f98 implements Serializable {
    public final h05 a;
    public final f98 b;

    public g71(h05 h05Var, f98 f98Var) {
        this.a = h05Var;
        this.b = f98Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        h05 h05Var = this.a;
        return this.b.compare(h05Var.apply(obj), h05Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof g71) {
                g71 g71Var = (g71) obj;
                if (this.a.equals(g71Var.a) && this.b.equals(g71Var.b)) {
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
