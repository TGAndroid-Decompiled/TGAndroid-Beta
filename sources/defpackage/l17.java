package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class l17 {
    public final f37 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final k17 e;
    public final Bundle f;

    public l17(f37 f37Var, int i, int i2, boolean z, k17 k17Var, Bundle bundle) {
        this.a = f37Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = k17Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l17)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        l17 l17Var = (l17) obj;
        k17 k17Var = l17Var.e;
        k17 k17Var2 = this.e;
        if (k17Var2 == null && k17Var == null) {
            return this.a.equals(l17Var.a);
        }
        return Objects.equals(k17Var2, k17Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        f37 f37Var = this.a;
        sb.append(f37Var.a.a);
        sb.append(", uid=");
        return to9.l(sb, f37Var.a.c, "}");
    }
}
