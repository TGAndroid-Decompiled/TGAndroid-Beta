package defpackage;

import android.os.Bundle;
public final class l17 {
    public final Bundle a;
    public i27 b;

    public l17(i27 i27Var, boolean z) {
        if (i27Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = i27Var;
            bundle.putBundle("selector", i27Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        ji6.l("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            i27 b = i27.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = i27.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l17) {
            l17 l17Var = (l17) obj;
            a();
            i27 i27Var = this.b;
            l17Var.a();
            if (i27Var.equals(l17Var.b) && b() == l17Var.b()) {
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
        i27 i27Var = this.b;
        i27Var.a();
        sb.append(!i27Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
