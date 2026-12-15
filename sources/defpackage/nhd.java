package defpackage;

import java.util.Arrays;
public final class nhd {
    public final hp a;
    public final yb4 b;

    public nhd(hp hpVar, yb4 yb4Var) {
        this.a = hpVar;
        this.b = yb4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nhd) {
            nhd nhdVar = (nhd) obj;
            if (j6f.a(this.a, nhdVar.a) && j6f.a(this.b, nhdVar.b)) {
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
        yt4 yt4Var = new yt4(this);
        yt4Var.e(this.a, "key");
        yt4Var.e(this.b, "feature");
        return yt4Var.toString();
    }
}
