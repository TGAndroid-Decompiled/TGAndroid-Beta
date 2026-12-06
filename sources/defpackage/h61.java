package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class h61 extends r08 implements Serializable {
    public final kv4 a;
    public final r08 b;

    public h61(kv4 kv4Var, r08 r08Var) {
        this.a = kv4Var;
        this.b = r08Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        kv4 kv4Var = this.a;
        return this.b.compare(kv4Var.apply(obj), kv4Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof h61) {
                h61 h61Var = (h61) obj;
                if (this.a.equals(h61Var.a) && this.b.equals(h61Var.b)) {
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
