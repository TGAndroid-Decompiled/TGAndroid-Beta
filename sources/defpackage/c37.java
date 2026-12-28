package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class c37 {
    public final w47 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final b37 e;
    public final Bundle f;

    public c37(w47 w47Var, int i, int i2, boolean z, b37 b37Var, Bundle bundle) {
        this.a = w47Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = b37Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c37)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        c37 c37Var = (c37) obj;
        b37 b37Var = c37Var.e;
        b37 b37Var2 = this.e;
        if (b37Var2 == null && b37Var == null) {
            return this.a.equals(c37Var.a);
        }
        return Objects.equals(b37Var2, b37Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        w47 w47Var = this.a;
        sb.append(w47Var.a.a);
        sb.append(", uid=");
        return emb.k(sb, w47Var.a.c, "}");
    }
}
