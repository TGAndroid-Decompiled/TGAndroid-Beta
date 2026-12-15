package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class p61 extends s28 implements Serializable {
    public final dw4 a;
    public final s28 b;

    public p61(dw4 dw4Var, s28 s28Var) {
        this.a = dw4Var;
        this.b = s28Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        dw4 dw4Var = this.a;
        return this.b.compare(dw4Var.apply(obj), dw4Var.apply(obj2));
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
