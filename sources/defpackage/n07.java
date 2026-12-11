package defpackage;

import android.os.Bundle;
public final class n07 {
    public final Bundle a;
    public j17 b;

    public n07(j17 j17Var, boolean z) {
        if (j17Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = j17Var;
            bundle.putBundle("selector", j17Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        ih6.i("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            j17 b = j17.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = j17.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n07) {
            n07 n07Var = (n07) obj;
            a();
            j17 j17Var = this.b;
            n07Var.a();
            if (j17Var.equals(n07Var.b) && b() == n07Var.b()) {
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
        j17 j17Var = this.b;
        j17Var.a();
        sb.append(!j17Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
