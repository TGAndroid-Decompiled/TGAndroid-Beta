package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class b07 {
    public final v17 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final a07 e;
    public final Bundle f;

    public b07(v17 v17Var, int i, int i2, boolean z, a07 a07Var, Bundle bundle) {
        this.a = v17Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = a07Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b07)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        b07 b07Var = (b07) obj;
        a07 a07Var = b07Var.e;
        a07 a07Var2 = this.e;
        if (a07Var2 == null && a07Var == null) {
            return this.a.equals(b07Var.a);
        }
        return Objects.equals(a07Var2, a07Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        v17 v17Var = this.a;
        sb.append(v17Var.a.a);
        sb.append(", uid=");
        return mm9.k(sb, v17Var.a.c, "}");
    }
}
