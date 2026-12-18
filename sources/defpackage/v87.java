package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class v87 {
    public final oa7 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final u87 e;
    public final Bundle f;

    public v87(oa7 oa7Var, int i, int i2, boolean z, u87 u87Var, Bundle bundle) {
        this.a = oa7Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = u87Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v87)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        v87 v87Var = (v87) obj;
        u87 u87Var = v87Var.e;
        u87 u87Var2 = this.e;
        if (u87Var2 == null && u87Var == null) {
            return this.a.equals(v87Var.a);
        }
        return Objects.equals(u87Var2, u87Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        oa7 oa7Var = this.a;
        sb.append(oa7Var.a.a);
        sb.append(", uid=");
        return cyb.h(sb, oa7Var.a.c, "}");
    }
}
