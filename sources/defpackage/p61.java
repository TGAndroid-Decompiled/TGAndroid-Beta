package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class p61 extends r28 implements Serializable {
    public final cw4 a;
    public final r28 b;

    public p61(cw4 cw4Var, r28 r28Var) {
        this.a = cw4Var;
        this.b = r28Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        cw4 cw4Var = this.a;
        return this.b.compare(cw4Var.apply(obj), cw4Var.apply(obj2));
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
