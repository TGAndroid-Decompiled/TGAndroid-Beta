package defpackage;

import android.content.Context;
public final class ic0 extends a73 {
    public final Context a;
    public final fo2 b;
    public final fo2 c;
    public final String d;

    public ic0(Context context, fo2 fo2Var, fo2 fo2Var2, String str) {
        if (context != null) {
            this.a = context;
            if (fo2Var != null) {
                this.b = fo2Var;
                if (fo2Var2 != null) {
                    this.c = fo2Var2;
                    if (str != null) {
                        this.d = str;
                        return;
                    } else {
                        uod.j("Null backendName");
                        throw null;
                    }
                }
                uod.j("Null monotonicClock");
                throw null;
            }
            uod.j("Null wallClock");
            throw null;
        }
        uod.j("Null applicationContext");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a73) {
            ic0 ic0Var = (ic0) ((a73) obj);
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
