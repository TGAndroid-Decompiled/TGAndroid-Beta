package defpackage;

import android.os.Bundle;
public final class uz6 {
    public final Bundle a;
    public r07 b;

    public uz6(r07 r07Var, boolean z) {
        if (r07Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = r07Var;
            bundle.putBundle("selector", r07Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        eg6.i("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            r07 b = r07.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = r07.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uz6) {
            uz6 uz6Var = (uz6) obj;
            a();
            r07 r07Var = this.b;
            uz6Var.a();
            if (r07Var.equals(uz6Var.b) && b() == uz6Var.b()) {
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
        r07 r07Var = this.b;
        r07Var.a();
        sb.append(!r07Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
