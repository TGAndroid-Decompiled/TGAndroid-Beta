package defpackage;

import android.os.Bundle;
public final class f77 {
    public final Bundle a;
    public b87 b;

    public f77(b87 b87Var, boolean z) {
        if (b87Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = b87Var;
            bundle.putBundle("selector", b87Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        nn6.k("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            b87 b = b87.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = b87.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f77) {
            f77 f77Var = (f77) obj;
            a();
            b87 b87Var = this.b;
            f77Var.a();
            if (b87Var.equals(f77Var.b) && b() == f77Var.b()) {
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
        b87 b87Var = this.b;
        b87Var.a();
        sb.append(!b87Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
