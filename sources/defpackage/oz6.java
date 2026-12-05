package defpackage;

import android.os.Bundle;
public final class oz6 {
    public final Bundle a;
    public l07 b;

    public oz6(l07 l07Var, boolean z) {
        if (l07Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = l07Var;
            bundle.putBundle("selector", l07Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        zf6.i("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            l07 b = l07.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = l07.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oz6) {
            oz6 oz6Var = (oz6) obj;
            a();
            l07 l07Var = this.b;
            oz6Var.a();
            if (l07Var.equals(oz6Var.b) && b() == oz6Var.b()) {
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
        l07 l07Var = this.b;
        l07Var.a();
        sb.append(!l07Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
