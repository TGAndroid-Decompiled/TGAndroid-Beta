package defpackage;

import android.os.Bundle;
public final class cz6 {
    public final Bundle a;
    public zz6 b;

    public cz6(zz6 zz6Var, boolean z) {
        if (zz6Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = zz6Var;
            bundle.putBundle("selector", zz6Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        nf6.i("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            zz6 b = zz6.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = zz6.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cz6) {
            cz6 cz6Var = (cz6) obj;
            a();
            zz6 zz6Var = this.b;
            cz6Var.a();
            if (zz6Var.equals(cz6Var.b) && b() == cz6Var.b()) {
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
        zz6 zz6Var = this.b;
        zz6Var.a();
        sb.append(!zz6Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
