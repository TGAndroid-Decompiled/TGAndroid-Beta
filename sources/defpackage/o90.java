package defpackage;

import android.content.Context;
public final class o90 extends j23 {
    public final Context a;
    public final xj2 b;
    public final xj2 c;
    public final String d;

    public o90(Context context, xj2 xj2Var, xj2 xj2Var2, String str) {
        if (context != null) {
            this.a = context;
            if (xj2Var != null) {
                this.b = xj2Var;
                if (xj2Var2 != null) {
                    this.c = xj2Var2;
                    if (str != null) {
                        this.d = str;
                        return;
                    } else {
                        m6d.h("Null backendName");
                        throw null;
                    }
                }
                m6d.h("Null monotonicClock");
                throw null;
            }
            m6d.h("Null wallClock");
            throw null;
        }
        m6d.h("Null applicationContext");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j23) {
            o90 o90Var = (o90) ((j23) obj);
            if (this.a.equals(o90Var.a) && this.b.equals(o90Var.b) && this.c.equals(o90Var.c) && this.d.equals(o90Var.d)) {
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
        return b00.k(sb, this.d, "}");
    }
}
