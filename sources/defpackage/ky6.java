package defpackage;

import android.net.Uri;
public final class ky6 {
    public static final String b;
    public final Uri a;

    static {
        String str = wkc.a;
        b = "0";
    }

    public ky6(so4 so4Var) {
        this.a = (Uri) so4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof ky6) && this.a.equals(((ky6) obj).a)) {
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
