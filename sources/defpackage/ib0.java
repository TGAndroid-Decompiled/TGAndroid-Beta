package defpackage;

import android.content.Context;
public final class ib0 extends x53 {
    public final Context a;
    public final cn2 b;
    public final cn2 c;
    public final String d;

    public ib0(Context context, cn2 cn2Var, cn2 cn2Var2, String str) {
        if (context != null) {
            this.a = context;
            if (cn2Var != null) {
                this.b = cn2Var;
                if (cn2Var2 != null) {
                    this.c = cn2Var2;
                    if (str != null) {
                        this.d = str;
                        return;
                    } else {
                        ild.c("Null backendName");
                        throw null;
                    }
                }
                ild.c("Null monotonicClock");
                throw null;
            }
            ild.c("Null wallClock");
            throw null;
        }
        ild.c("Null applicationContext");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x53) {
            ib0 ib0Var = (ib0) ((x53) obj);
            if (this.a.equals(ib0Var.a) && this.b.equals(ib0Var.b) && this.c.equals(ib0Var.c) && this.d.equals(ib0Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return y40.k(sb, this.d, "}");
    }
}
