package defpackage;

import android.os.Bundle;
public final class q27 {
    public final Bundle a;
    public m37 b;

    public q27(m37 m37Var, boolean z) {
        if (m37Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = m37Var;
            bundle.putBundle("selector", m37Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        vi6.i("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            m37 b = m37.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = m37.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q27) {
            q27 q27Var = (q27) obj;
            a();
            m37 m37Var = this.b;
            q27Var.a();
            if (m37Var.equals(q27Var.b) && b() == q27Var.b()) {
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
        m37 m37Var = this.b;
        m37Var.a();
        sb.append(!m37Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
