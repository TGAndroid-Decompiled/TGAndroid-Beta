package defpackage;

import android.os.Bundle;
public final class h17 {
    public final Bundle a;
    public d27 b;

    public h17(d27 d27Var, boolean z) {
        if (d27Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = d27Var;
            bundle.putBundle("selector", d27Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        ei6.j("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            d27 b = d27.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = d27.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h17) {
            h17 h17Var = (h17) obj;
            a();
            d27 d27Var = this.b;
            h17Var.a();
            if (d27Var.equals(h17Var.b) && b() == h17Var.b()) {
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
        d27 d27Var = this.b;
        d27Var.a();
        sb.append(!d27Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
