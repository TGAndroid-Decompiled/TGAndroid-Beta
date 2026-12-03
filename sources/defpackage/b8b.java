package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class b8b {
    public final int a;
    public final long b;
    public final Uri c;
    public final is5 d;
    public final is5 e;

    public b8b(int i, long j, Uri uri, se9 se9Var, se9 se9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = is5.q(se9Var);
        this.e = is5.q(se9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b8b)) {
            return false;
        }
        b8b b8bVar = (b8b) obj;
        if (this.a == b8bVar.a && this.b == b8bVar.b && Objects.equals(this.c, b8bVar.c) && Objects.equals(this.d, b8bVar.d) && Objects.equals(this.e, b8bVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
