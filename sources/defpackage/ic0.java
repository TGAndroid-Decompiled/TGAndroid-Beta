package defpackage;

import android.content.Context;
public final class ic0 extends y63 {
    public final Context a;
    public final do2 b;
    public final do2 c;
    public final String d;

    public ic0(Context context, do2 do2Var, do2 do2Var2, String str) {
        if (context != null) {
            this.a = context;
            if (do2Var != null) {
                this.b = do2Var;
                if (do2Var2 != null) {
                    this.c = do2Var2;
                    if (str != null) {
                        this.d = str;
                        return;
                    } else {
                        pod.j("Null backendName");
                        throw null;
                    }
                }
                pod.j("Null monotonicClock");
                throw null;
            }
            pod.j("Null wallClock");
            throw null;
        }
        pod.j("Null applicationContext");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y63) {
            ic0 ic0Var = (ic0) ((y63) obj);
            if (this.a.equals(ic0Var.a) && this.b.equals(ic0Var.b) && this.c.equals(ic0Var.c) && this.d.equals(ic0Var.d)) {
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
        return y50.k(sb, this.d, "}");
    }
}
