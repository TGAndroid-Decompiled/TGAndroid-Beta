package defpackage;

import java.util.Arrays;
public final class kfd {
    public final gp a;
    public final hb4 b;

    public kfd(gp gpVar, hb4 hb4Var) {
        this.a = gpVar;
        this.b = hb4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kfd) {
            kfd kfdVar = (kfd) obj;
            if (d4f.a(this.a, kfdVar.a) && d4f.a(this.b, kfdVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        it4 it4Var = new it4(this);
        it4Var.d(this.a, "key");
        it4Var.d(this.b, "feature");
        return it4Var.toString();
    }
}
