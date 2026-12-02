package defpackage;

import android.net.Uri;
public final class ow6 {
    public static final String b;
    public final Uri a;

    static {
        String str = hic.a;
        b = "0";
    }

    public ow6(gj4 gj4Var) {
        this.a = (Uri) gj4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof ow6) && this.a.equals(((ow6) obj).a)) {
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
