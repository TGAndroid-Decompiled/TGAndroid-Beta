package defpackage;

import android.content.Context;
public final class ra0 extends c43 {
    public final Context a;
    public final jl2 b;
    public final jl2 c;
    public final String d;

    public ra0(Context context, jl2 jl2Var, jl2 jl2Var2, String str) {
        if (context != null) {
            this.a = context;
            if (jl2Var != null) {
                this.b = jl2Var;
                if (jl2Var2 != null) {
                    this.c = jl2Var2;
                    if (str != null) {
                        this.d = str;
                        return;
                    } else {
                        i8d.i("Null backendName");
                        throw null;
                    }
                }
                i8d.i("Null monotonicClock");
                throw null;
            }
            i8d.i("Null wallClock");
            throw null;
        }
        i8d.i("Null applicationContext");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c43) {
            ra0 ra0Var = (ra0) ((c43) obj);
            if (this.a.equals(ra0Var.a) && this.b.equals(ra0Var.b) && this.c.equals(ra0Var.c) && this.d.equals(ra0Var.d)) {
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
        return f10.k(sb, this.d, "}");
    }
}
