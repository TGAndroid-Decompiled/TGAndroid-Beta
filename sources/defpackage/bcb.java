package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class bcb {
    public final int a;
    public final long b;
    public final Uri c;
    public final wu5 d;
    public final wu5 e;

    public bcb(int i, long j, Uri uri, fi9 fi9Var, fi9 fi9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = wu5.q(fi9Var);
        this.e = wu5.q(fi9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bcb)) {
            return false;
        }
        bcb bcbVar = (bcb) obj;
        if (this.a == bcbVar.a && this.b == bcbVar.b && Objects.equals(this.c, bcbVar.c) && Objects.equals(this.d, bcbVar.d) && Objects.equals(this.e, bcbVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
