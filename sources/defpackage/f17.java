package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class f17 {
    public final z27 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final e17 e;
    public final Bundle f;

    public f17(z27 z27Var, int i, int i2, boolean z, e17 e17Var, Bundle bundle) {
        this.a = z27Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = e17Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f17)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        f17 f17Var = (f17) obj;
        e17 e17Var = f17Var.e;
        e17 e17Var2 = this.e;
        if (e17Var2 == null && e17Var == null) {
            return this.a.equals(f17Var.a);
        }
        return Objects.equals(e17Var2, e17Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        z27 z27Var = this.a;
        sb.append(z27Var.a.a);
        sb.append(", uid=");
        return io9.k(sb, z27Var.a.c, "}");
    }
}
