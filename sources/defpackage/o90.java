package defpackage;

import android.content.Context;
public final class o90 extends k23 {
    public final Context a;
    public final yj2 b;
    public final yj2 c;
    public final String d;

    public o90(Context context, yj2 yj2Var, yj2 yj2Var2, String str) {
        if (context != null) {
            this.a = context;
            if (yj2Var != null) {
                this.b = yj2Var;
                if (yj2Var2 != null) {
                    this.c = yj2Var2;
                    if (str != null) {
                        this.d = str;
                        return;
                    } else {
                        p4d.j("Null backendName");
                        throw null;
                    }
                }
                p4d.j("Null monotonicClock");
                throw null;
            }
            p4d.j("Null wallClock");
            throw null;
        }
        p4d.j("Null applicationContext");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k23) {
            o90 o90Var = (o90) ((k23) obj);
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
