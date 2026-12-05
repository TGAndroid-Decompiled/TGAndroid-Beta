package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class p9b {
    public final int a;
    public final long b;
    public final Uri c;
    public final rs5 d;
    public final rs5 e;

    public p9b(int i, long j, Uri uri, yf9 yf9Var, yf9 yf9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = rs5.q(yf9Var);
        this.e = rs5.q(yf9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p9b)) {
            return false;
        }
        p9b p9bVar = (p9b) obj;
        if (this.a == p9bVar.a && this.b == p9bVar.b && Objects.equals(this.c, p9bVar.c) && Objects.equals(this.d, p9bVar.d) && Objects.equals(this.e, p9bVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
