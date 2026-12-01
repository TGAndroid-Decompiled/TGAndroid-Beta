package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class j7b {
    public final int a;
    public final long b;
    public final Uri c;
    public final or5 d;
    public final or5 e;

    public j7b(int i, long j, Uri uri, de9 de9Var, de9 de9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = or5.q(de9Var);
        this.e = or5.q(de9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7b)) {
            return false;
        }
        j7b j7bVar = (j7b) obj;
        if (this.a == j7bVar.a && this.b == j7bVar.b && Objects.equals(this.c, j7bVar.c) && Objects.equals(this.d, j7bVar.d) && Objects.equals(this.e, j7bVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
