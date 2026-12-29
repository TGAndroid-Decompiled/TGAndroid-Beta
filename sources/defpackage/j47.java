package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class j47 {
    public final e67 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final i47 e;
    public final Bundle f;

    public j47(e67 e67Var, int i, int i2, boolean z, i47 i47Var, Bundle bundle) {
        this.a = e67Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = i47Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j47)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        j47 j47Var = (j47) obj;
        i47 i47Var = j47Var.e;
        i47 i47Var2 = this.e;
        if (i47Var2 == null && i47Var == null) {
            return this.a.equals(j47Var.a);
        }
        return Objects.equals(i47Var2, i47Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        e67 e67Var = this.a;
        sb.append(e67Var.a.a);
        sb.append(", uid=");
        return mob.k(sb, e67Var.a.c, "}");
    }
}
