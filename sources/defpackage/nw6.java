package defpackage;

import android.net.Uri;
public final class nw6 {
    public static final String b;
    public final Uri a;

    static {
        String str = gic.a;
        b = "0";
    }

    public nw6(fj4 fj4Var) {
        this.a = (Uri) fj4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof nw6) && this.a.equals(((nw6) obj).a)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
