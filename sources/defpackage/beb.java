package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class beb {
    public final int a;
    public final long b;
    public final Uri c;
    public final lv5 d;
    public final lv5 e;

    public beb(int i, long j, Uri uri, gk9 gk9Var, gk9 gk9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = lv5.q(gk9Var);
        this.e = lv5.q(gk9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof beb)) {
            return false;
        }
        beb bebVar = (beb) obj;
        if (this.a == bebVar.a && this.b == bebVar.b && Objects.equals(this.c, bebVar.c) && Objects.equals(this.d, bebVar.d) && Objects.equals(this.e, bebVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
