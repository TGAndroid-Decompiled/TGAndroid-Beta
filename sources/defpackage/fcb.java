package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class fcb {
    public final int a;
    public final long b;
    public final Uri c;
    public final zu5 d;
    public final zu5 e;

    public fcb(int i, long j, Uri uri, ji9 ji9Var, ji9 ji9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = zu5.q(ji9Var);
        this.e = zu5.q(ji9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fcb)) {
            return false;
        }
        fcb fcbVar = (fcb) obj;
        if (this.a == fcbVar.a && this.b == fcbVar.b && Objects.equals(this.c, fcbVar.c) && Objects.equals(this.d, fcbVar.d) && Objects.equals(this.e, fcbVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
