package defpackage;

import android.os.Bundle;
public final class mx6 {
    public final Bundle a;
    public iy6 b;

    public mx6(iy6 iy6Var, boolean z) {
        if (iy6Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = iy6Var;
            bundle.putBundle("selector", iy6Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        wd6.i("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            iy6 b = iy6.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = iy6.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mx6) {
            mx6 mx6Var = (mx6) obj;
            a();
            iy6 iy6Var = this.b;
            mx6Var.a();
            if (iy6Var.equals(mx6Var.b) && b() == mx6Var.b()) {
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
        iy6 iy6Var = this.b;
        iy6Var.a();
        sb.append(!iy6Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
