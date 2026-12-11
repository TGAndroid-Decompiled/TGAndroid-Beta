package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class pab {
    public final int a;
    public final long b;
    public final Uri c;
    public final bu5 d;
    public final bu5 e;

    public pab(int i, long j, Uri uri, dh9 dh9Var, dh9 dh9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = bu5.q(dh9Var);
        this.e = bu5.q(dh9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pab)) {
            return false;
        }
        pab pabVar = (pab) obj;
        if (this.a == pabVar.a && this.b == pabVar.b && Objects.equals(this.c, pabVar.c) && Objects.equals(this.d, pabVar.d) && Objects.equals(this.e, pabVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
