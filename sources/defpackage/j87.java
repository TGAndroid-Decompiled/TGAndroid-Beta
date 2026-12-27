package defpackage;

import android.os.Bundle;
public final class j87 {
    public final Bundle a;
    public f97 b;

    public j87(f97 f97Var, boolean z) {
        if (f97Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = f97Var;
            bundle.putBundle("selector", f97Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        po6.j("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            f97 b = f97.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = f97.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j87) {
            j87 j87Var = (j87) obj;
            a();
            f97 f97Var = this.b;
            j87Var.a();
            if (f97Var.equals(j87Var.b) && b() == j87Var.b()) {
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
        f97 f97Var = this.b;
        f97Var.a();
        sb.append(!f97Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
