package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class uy6 {
    public final o07 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final ty6 e;
    public final Bundle f;

    public uy6(o07 o07Var, int i, int i2, boolean z, ty6 ty6Var, Bundle bundle) {
        this.a = o07Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = ty6Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uy6)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        uy6 uy6Var = (uy6) obj;
        ty6 ty6Var = uy6Var.e;
        ty6 ty6Var2 = this.e;
        if (ty6Var2 == null && ty6Var == null) {
            return this.a.equals(uy6Var.a);
        }
        return Objects.equals(ty6Var2, ty6Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        o07 o07Var = this.a;
        sb.append(o07Var.a.a);
        sb.append(", uid=");
        return mk9.l(sb, o07Var.a.c, "}");
    }
}
