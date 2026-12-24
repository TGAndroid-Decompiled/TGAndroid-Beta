package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class ha7 {
    public final bc7 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final ga7 e;
    public final Bundle f;

    public ha7(bc7 bc7Var, int i, int i2, boolean z, ga7 ga7Var, Bundle bundle) {
        this.a = bc7Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = ga7Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ha7)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        ha7 ha7Var = (ha7) obj;
        ga7 ga7Var = ha7Var.e;
        ga7 ga7Var2 = this.e;
        if (ga7Var2 == null && ga7Var == null) {
            return this.a.equals(ha7Var.a);
        }
        return Objects.equals(ga7Var2, ga7Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        bc7 bc7Var = this.a;
        sb.append(bc7Var.a.a);
        sb.append(", uid=");
        return xyb.i(sb, bc7Var.a.c, "}");
    }
}
