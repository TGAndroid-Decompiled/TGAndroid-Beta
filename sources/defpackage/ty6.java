package defpackage;

import android.net.Uri;
public final class ty6 {
    public static final String b;
    public final Uri a;

    static {
        String str = gmc.a;
        b = "0";
    }

    public ty6(vl4 vl4Var) {
        this.a = (Uri) vl4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof ty6) && this.a.equals(((ty6) obj).a)) {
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
