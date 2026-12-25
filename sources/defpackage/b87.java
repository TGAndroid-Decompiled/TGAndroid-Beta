package defpackage;

import android.os.Bundle;
public final class b87 {
    public final Bundle a;
    public y87 b;

    public b87(y87 y87Var, boolean z) {
        if (y87Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = y87Var;
            bundle.putBundle("selector", y87Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        to6.k("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            y87 b = y87.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = y87.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b87) {
            b87 b87Var = (b87) obj;
            a();
            y87 y87Var = this.b;
            b87Var.a();
            if (y87Var.equals(b87Var.b) && b() == b87Var.b()) {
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
        y87 y87Var = this.b;
        y87Var.a();
        sb.append(!y87Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
