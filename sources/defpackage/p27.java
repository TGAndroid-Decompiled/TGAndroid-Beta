package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class p27 {
    public final j47 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final o27 e;
    public final Bundle f;

    public p27(j47 j47Var, int i, int i2, boolean z, o27 o27Var, Bundle bundle) {
        this.a = j47Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = o27Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p27)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        p27 p27Var = (p27) obj;
        o27 o27Var = p27Var.e;
        o27 o27Var2 = this.e;
        if (o27Var2 == null && o27Var == null) {
            return this.a.equals(p27Var.a);
        }
        return Objects.equals(o27Var2, o27Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        j47 j47Var = this.a;
        sb.append(j47Var.a.a);
        sb.append(", uid=");
        return op9.l(sb, j47Var.a.c, "}");
    }
}
