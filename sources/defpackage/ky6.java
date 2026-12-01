package defpackage;

import android.os.Bundle;
public final class ky6 {
    public final Bundle a;
    public hz6 b;

    public ky6(hz6 hz6Var, boolean z) {
        if (hz6Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = hz6Var;
            bundle.putBundle("selector", hz6Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        ue6.j("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            hz6 b = hz6.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = hz6.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ky6) {
            ky6 ky6Var = (ky6) obj;
            a();
            hz6 hz6Var = this.b;
            ky6Var.a();
            if (hz6Var.equals(ky6Var.b) && b() == ky6Var.b()) {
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
        hz6 hz6Var = this.b;
        hz6Var.a();
        sb.append(!hz6Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
