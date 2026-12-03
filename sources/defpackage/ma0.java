package defpackage;

import android.content.Context;
public final class ma0 extends y33 {
    public final Context a;
    public final fl2 b;
    public final fl2 c;
    public final String d;

    public ma0(Context context, fl2 fl2Var, fl2 fl2Var2, String str) {
        if (context != null) {
            this.a = context;
            if (fl2Var != null) {
                this.b = fl2Var;
                if (fl2Var2 != null) {
                    this.c = fl2Var2;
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
        if (obj instanceof y33) {
            ma0 ma0Var = (ma0) ((y33) obj);
            if (this.a.equals(ma0Var.a) && this.b.equals(ma0Var.b) && this.c.equals(ma0Var.c) && this.d.equals(ma0Var.d)) {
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
        return a10.k(sb, this.d, "}");
    }
}
