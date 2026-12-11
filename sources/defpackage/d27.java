package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class d27 {
    public final x37 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final c27 e;
    public final Bundle f;

    public d27(x37 x37Var, int i, int i2, boolean z, c27 c27Var, Bundle bundle) {
        this.a = x37Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = c27Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d27)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        d27 d27Var = (d27) obj;
        c27 c27Var = d27Var.e;
        c27 c27Var2 = this.e;
        if (c27Var2 == null && c27Var == null) {
            return this.a.equals(d27Var.a);
        }
        return Objects.equals(c27Var2, c27Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        x37 x37Var = this.a;
        sb.append(x37Var.a.a);
        sb.append(", uid=");
        return gp9.l(sb, x37Var.a.c, "}");
    }
}
