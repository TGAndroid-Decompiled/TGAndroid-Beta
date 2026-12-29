package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class ccb {
    public final int a;
    public final long b;
    public final Uri c;
    public final fv5 d;
    public final fv5 e;

    public ccb(int i, long j, Uri uri, gj9 gj9Var, gj9 gj9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = fv5.q(gj9Var);
        this.e = fv5.q(gj9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ccb)) {
            return false;
        }
        ccb ccbVar = (ccb) obj;
        if (this.a == ccbVar.a && this.b == ccbVar.b && Objects.equals(this.c, ccbVar.c) && Objects.equals(this.d, ccbVar.d) && Objects.equals(this.e, ccbVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
