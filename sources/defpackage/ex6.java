package defpackage;

import android.os.Bundle;
public final class ex6 {
    public final Bundle a;
    public ay6 b;

    public ex6(ay6 ay6Var, boolean z) {
        if (ay6Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = ay6Var;
            bundle.putBundle("selector", ay6Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        no5.i("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            ay6 b = ay6.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = ay6.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ex6) {
            ex6 ex6Var = (ex6) obj;
            a();
            ay6 ay6Var = this.b;
            ex6Var.a();
            if (ay6Var.equals(ex6Var.b) && b() == ex6Var.b()) {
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
        ay6 ay6Var = this.b;
        ay6Var.a();
        sb.append(!ay6Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
