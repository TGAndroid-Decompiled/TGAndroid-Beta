package defpackage;

import android.os.Bundle;
public final class s27 {
    public final Bundle a;
    public p37 b;

    public s27(p37 p37Var, boolean z) {
        if (p37Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = p37Var;
            bundle.putBundle("selector", p37Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        ej6.j("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            p37 b = p37.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = p37.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s27) {
            s27 s27Var = (s27) obj;
            a();
            p37 p37Var = this.b;
            s27Var.a();
            if (p37Var.equals(s27Var.b) && b() == s27Var.b()) {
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
        p37 p37Var = this.b;
        p37Var.a();
        sb.append(!p37Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
