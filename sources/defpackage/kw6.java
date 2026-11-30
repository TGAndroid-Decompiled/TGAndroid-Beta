package defpackage;

import android.os.Bundle;
public final class kw6 {
    public final Bundle a;
    public hx6 b;

    public kw6(hx6 hx6Var, boolean z) {
        if (hx6Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = hx6Var;
            bundle.putBundle("selector", hx6Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        kr5.i("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            hx6 b = hx6.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = hx6.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kw6) {
            kw6 kw6Var = (kw6) obj;
            a();
            hx6 hx6Var = this.b;
            kw6Var.a();
            if (hx6Var.equals(kw6Var.b) && b() == kw6Var.b()) {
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
        hx6 hx6Var = this.b;
        hx6Var.a();
        sb.append(!hx6Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
