package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class a37 {
    public final v47 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final z27 e;
    public final Bundle f;

    public a37(v47 v47Var, int i, int i2, boolean z, z27 z27Var, Bundle bundle) {
        this.a = v47Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z27Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a37)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        a37 a37Var = (a37) obj;
        z27 z27Var = a37Var.e;
        z27 z27Var2 = this.e;
        if (z27Var2 == null && z27Var == null) {
            return this.a.equals(a37Var.a);
        }
        return Objects.equals(z27Var2, z27Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        v47 v47Var = this.a;
        sb.append(v47Var.a.a);
        sb.append(", uid=");
        return ps9.k(sb, v47Var.a.c, "}");
    }
}
