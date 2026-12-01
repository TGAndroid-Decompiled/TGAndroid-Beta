package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class f7b {
    public final int a;
    public final long b;
    public final Uri c;
    public final or5 d;
    public final or5 e;

    public f7b(int i, long j, Uri uri, zd9 zd9Var, zd9 zd9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = or5.q(zd9Var);
        this.e = or5.q(zd9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f7b)) {
            return false;
        }
        f7b f7bVar = (f7b) obj;
        if (this.a == f7bVar.a && this.b == f7bVar.b && Objects.equals(this.c, f7bVar.c) && Objects.equals(this.d, f7bVar.d) && Objects.equals(this.e, f7bVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
