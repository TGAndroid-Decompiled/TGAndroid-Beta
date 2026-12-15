package defpackage;

import android.os.Bundle;
public final class k17 {
    public final Bundle a;
    public g27 b;

    public k17(g27 g27Var, boolean z) {
        if (g27Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = g27Var;
            bundle.putBundle("selector", g27Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        gi6.j("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            g27 b = g27.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = g27.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k17) {
            k17 k17Var = (k17) obj;
            a();
            g27 g27Var = this.b;
            k17Var.a();
            if (g27Var.equals(k17Var.b) && b() == k17Var.b()) {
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
        g27 g27Var = this.b;
        g27Var.a();
        sb.append(!g27Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
