package defpackage;

import android.net.Uri;
public final class uv6 {
    public static final String b;
    public final Uri a;

    static {
        String str = mhc.a;
        b = "0";
    }

    public uv6(li4 li4Var) {
        this.a = (Uri) li4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof uv6) && this.a.equals(((uv6) obj).a)) {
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
