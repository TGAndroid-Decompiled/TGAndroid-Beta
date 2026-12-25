package defpackage;

import android.net.Uri;
public final class p57 {
    public static final String b;
    public final Uri a;

    static {
        String str = swc.a;
        b = "0";
    }

    public p57(jo4 jo4Var) {
        this.a = (Uri) jo4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof p57) && this.a.equals(((p57) obj).a)) {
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
