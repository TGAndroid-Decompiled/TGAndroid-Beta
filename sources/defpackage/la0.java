package defpackage;

import android.content.Context;
public final class la0 extends x33 {
    public final Context a;
    public final el2 b;
    public final el2 c;
    public final String d;

    public la0(Context context, el2 el2Var, el2 el2Var2, String str) {
        if (context != null) {
            this.a = context;
            if (el2Var != null) {
                this.b = el2Var;
                if (el2Var2 != null) {
                    this.c = el2Var2;
                    if (str != null) {
                        this.d = str;
                        return;
                    } else {
                        h7d.j("Null backendName");
                        throw null;
                    }
                }
                h7d.j("Null monotonicClock");
                throw null;
            }
            h7d.j("Null wallClock");
            throw null;
        }
        h7d.j("Null applicationContext");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x33) {
            la0 la0Var = (la0) ((x33) obj);
            if (this.a.equals(la0Var.a) && this.b.equals(la0Var.b) && this.c.equals(la0Var.c) && this.d.equals(la0Var.d)) {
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
        return z00.k(sb, this.d, "}");
    }
}
