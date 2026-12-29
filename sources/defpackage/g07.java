package defpackage;

import android.net.Uri;
public final class g07 {
    public static final String b;
    public final Uri a;

    static {
        String str = lbf.a;
        b = "0";
    }

    public g07(zd3 zd3Var) {
        this.a = (Uri) zd3Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof g07) && this.a.equals(((g07) obj).a)) {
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
