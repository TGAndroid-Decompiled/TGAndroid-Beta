package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class a07 {
    public final u17 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final zz6 e;
    public final Bundle f;

    public a07(u17 u17Var, int i, int i2, boolean z, zz6 zz6Var, Bundle bundle) {
        this.a = u17Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = zz6Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a07)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        a07 a07Var = (a07) obj;
        zz6 zz6Var = a07Var.e;
        zz6 zz6Var2 = this.e;
        if (zz6Var2 == null && zz6Var == null) {
            return this.a.equals(a07Var.a);
        }
        return Objects.equals(zz6Var2, zz6Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        u17 u17Var = this.a;
        sb.append(u17Var.a.a);
        sb.append(", uid=");
        return jm9.k(sb, u17Var.a.c, "}");
    }
}
