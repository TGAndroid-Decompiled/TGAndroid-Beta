package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class p61 extends n28 implements Serializable {
    public final aw4 a;
    public final n28 b;

    public p61(aw4 aw4Var, n28 n28Var) {
        this.a = aw4Var;
        this.b = n28Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        aw4 aw4Var = this.a;
        return this.b.compare(aw4Var.apply(obj), aw4Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof p61) {
                p61 p61Var = (p61) obj;
                if (this.a.equals(p61Var.a) && this.b.equals(p61Var.b)) {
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
