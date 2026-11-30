package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class d6b {
    public final int a;
    public final long b;
    public final Uri c;
    public final sq5 d;
    public final sq5 e;

    public d6b(int i, long j, Uri uri, yc9 yc9Var, yc9 yc9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = sq5.q(yc9Var);
        this.e = sq5.q(yc9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d6b)) {
            return false;
        }
        d6b d6bVar = (d6b) obj;
        if (this.a == d6bVar.a && this.b == d6bVar.b && Objects.equals(this.c, d6bVar.c) && Objects.equals(this.d, d6bVar.d) && Objects.equals(this.e, d6bVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
