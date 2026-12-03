package defpackage;

import android.os.Bundle;
public final class dz6 {
    public final Bundle a;
    public a07 b;

    public dz6(a07 a07Var, boolean z) {
        if (a07Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = a07Var;
            bundle.putBundle("selector", a07Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        pf6.i("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            a07 b = a07.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = a07.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dz6) {
            dz6 dz6Var = (dz6) obj;
            a();
            a07 a07Var = this.b;
            dz6Var.a();
            if (a07Var.equals(dz6Var.b) && b() == dz6Var.b()) {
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
        a07 a07Var = this.b;
        a07Var.a();
        sb.append(!a07Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
