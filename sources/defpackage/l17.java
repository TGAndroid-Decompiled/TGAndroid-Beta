package defpackage;

import android.os.Bundle;
public final class l17 {
    public final Bundle a;
    public h27 b;

    public l17(h27 h27Var, boolean z) {
        if (h27Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = h27Var;
            bundle.putBundle("selector", h27Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        hi6.j("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            h27 b = h27.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = h27.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l17) {
            l17 l17Var = (l17) obj;
            a();
            h27 h27Var = this.b;
            l17Var.a();
            if (h27Var.equals(l17Var.b) && b() == l17Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        a();
        return this.b.hashCode() ^ b();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveryRequest{ selector=");
        a();
        sb.append(this.b);
        sb.append(", activeScan=");
        sb.append(b());
        sb.append(", isValid=");
        a();
        h27 h27Var = this.b;
        h27Var.a();
        sb.append(!h27Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
