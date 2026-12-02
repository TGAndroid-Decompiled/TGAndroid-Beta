package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class u07 {
    public final o27 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final t07 e;
    public final Bundle f;

    public u07(o27 o27Var, int i, int i2, boolean z, t07 t07Var, Bundle bundle) {
        this.a = o27Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = t07Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u07)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        u07 u07Var = (u07) obj;
        t07 t07Var = u07Var.e;
        t07 t07Var2 = this.e;
        if (t07Var2 == null && t07Var == null) {
            return this.a.equals(u07Var.a);
        }
        return Objects.equals(t07Var2, t07Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        o27 o27Var = this.a;
        sb.append(o27Var.a.a);
        sb.append(", uid=");
        return dn9.l(sb, o27Var.a.c, "}");
    }
}
