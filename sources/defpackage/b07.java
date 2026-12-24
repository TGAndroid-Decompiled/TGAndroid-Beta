package defpackage;

import android.net.Uri;
public final class b07 {
    public static final String b;
    public final Uri a;

    static {
        String str = spc.a;
        b = "0";
    }

    public b07(gm3 gm3Var) {
        this.a = (Uri) gm3Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof b07) && this.a.equals(((b07) obj).a)) {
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
