package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class jab {
    public final int a;
    public final long b;
    public final Uri c;
    public final dv5 d;
    public final dv5 e;

    public jab(int i, long j, Uri uri, oh9 oh9Var, oh9 oh9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = dv5.q(oh9Var);
        this.e = dv5.q(oh9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jab)) {
            return false;
        }
        jab jabVar = (jab) obj;
        if (this.a == jabVar.a && this.b == jabVar.b && Objects.equals(this.c, jabVar.c) && Objects.equals(this.d, jabVar.d) && Objects.equals(this.e, jabVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
