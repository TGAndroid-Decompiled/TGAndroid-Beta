package defpackage;

import android.os.Bundle;
public final class n17 {
    public final Bundle a;
    public j27 b;

    public n17(j27 j27Var, boolean z) {
        if (j27Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = j27Var;
            bundle.putBundle("selector", j27Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        ji6.j("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            j27 b = j27.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = j27.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n17) {
            n17 n17Var = (n17) obj;
            a();
            j27 j27Var = this.b;
            n17Var.a();
            if (j27Var.equals(n17Var.b) && b() == n17Var.b()) {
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
        j27 j27Var = this.b;
        j27Var.a();
        sb.append(!j27Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
