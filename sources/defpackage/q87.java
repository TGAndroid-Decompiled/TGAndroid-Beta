package defpackage;

import android.os.Bundle;
public final class q87 {
    public final Bundle a;
    public n97 b;

    public q87(n97 n97Var, boolean z) {
        if (n97Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = n97Var;
            bundle.putBundle("selector", n97Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        wo6.j("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            n97 b = n97.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = n97.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q87) {
            q87 q87Var = (q87) obj;
            a();
            n97 n97Var = this.b;
            q87Var.a();
            if (n97Var.equals(q87Var.b) && b() == q87Var.b()) {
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
        n97 n97Var = this.b;
        n97Var.a();
        sb.append(!n97Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
