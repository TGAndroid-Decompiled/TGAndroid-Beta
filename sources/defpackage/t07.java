package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class t07 {
    public final n27 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final s07 e;
    public final Bundle f;

    public t07(n27 n27Var, int i, int i2, boolean z, s07 s07Var, Bundle bundle) {
        this.a = n27Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = s07Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t07)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        t07 t07Var = (t07) obj;
        s07 s07Var = t07Var.e;
        s07 s07Var2 = this.e;
        if (s07Var2 == null && s07Var == null) {
            return this.a.equals(t07Var.a);
        }
        return Objects.equals(s07Var2, s07Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        n27 n27Var = this.a;
        sb.append(n27Var.a.a);
        sb.append(", uid=");
        return cn9.l(sb, n27Var.a.c, "}");
    }
}
