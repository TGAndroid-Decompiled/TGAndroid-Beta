package defpackage;

import android.content.Context;
public final class gc0 extends s63 {
    public final Context a;
    public final xn2 b;
    public final xn2 c;
    public final String d;

    public gc0(Context context, xn2 xn2Var, xn2 xn2Var2, String str) {
        if (context != null) {
            this.a = context;
            if (xn2Var != null) {
                this.b = xn2Var;
                if (xn2Var2 != null) {
                    this.c = xn2Var2;
                    if (str != null) {
                        this.d = str;
                        return;
                    } else {
                        yaf.i("Null backendName");
                        throw null;
                    }
                }
                yaf.i("Null monotonicClock");
                throw null;
            }
            yaf.i("Null wallClock");
            throw null;
        }
        yaf.i("Null applicationContext");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s63) {
            gc0 gc0Var = (gc0) ((s63) obj);
            if (this.a.equals(gc0Var.a) && this.b.equals(gc0Var.b) && this.c.equals(gc0Var.c) && this.d.equals(gc0Var.d)) {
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
        return w50.k(sb, this.d, "}");
    }
}
