package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class g47 {
    public final a67 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final f47 e;
    public final Bundle f;

    public g47(a67 a67Var, int i, int i2, boolean z, f47 f47Var, Bundle bundle) {
        this.a = a67Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = f47Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g47)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        g47 g47Var = (g47) obj;
        f47 f47Var = g47Var.e;
        f47 f47Var2 = this.e;
        if (f47Var2 == null && f47Var == null) {
            return this.a.equals(g47Var.a);
        }
        return Objects.equals(f47Var2, f47Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        a67 a67Var = this.a;
        sb.append(a67Var.a.a);
        sb.append(", uid=");
        return nu9.l(sb, a67Var.a.c, "}");
    }
}
