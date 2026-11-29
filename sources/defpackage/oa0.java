package defpackage;

import android.content.Context;
public final class oa0 extends g33 {
    public final Context a;
    public final wk2 b;
    public final wk2 c;
    public final String d;

    public oa0(Context context, wk2 wk2Var, wk2 wk2Var2, String str) {
        if (context != null) {
            this.a = context;
            if (wk2Var != null) {
                this.b = wk2Var;
                if (wk2Var2 != null) {
                    this.c = wk2Var2;
                    if (str != null) {
                        this.d = str;
                        return;
                    } else {
                        w3d.j("Null backendName");
                        throw null;
                    }
                }
                w3d.j("Null monotonicClock");
                throw null;
            }
            w3d.j("Null wallClock");
            throw null;
        }
        w3d.j("Null applicationContext");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g33) {
            oa0 oa0Var = (oa0) ((g33) obj);
            if (this.a.equals(oa0Var.a) && this.b.equals(oa0Var.b) && this.c.equals(oa0Var.c) && this.d.equals(oa0Var.d)) {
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
        return b10.k(sb, this.d, "}");
    }
}
