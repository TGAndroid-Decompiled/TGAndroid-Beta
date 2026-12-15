package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class ecb {
    public final int a;
    public final long b;
    public final Uri c;
    public final yu5 d;
    public final yu5 e;

    public ecb(int i, long j, Uri uri, ii9 ii9Var, ii9 ii9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = yu5.q(ii9Var);
        this.e = yu5.q(ii9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ecb)) {
            return false;
        }
        ecb ecbVar = (ecb) obj;
        if (this.a == ecbVar.a && this.b == ecbVar.b && Objects.equals(this.c, ecbVar.c) && Objects.equals(this.d, ecbVar.d) && Objects.equals(this.e, ecbVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
