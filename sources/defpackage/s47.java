package defpackage;

import android.net.Uri;
public final class s47 {
    public static final String b;
    public final Uri a;

    static {
        String str = ovc.a;
        b = "0";
    }

    public s47(hn4 hn4Var) {
        this.a = (Uri) hn4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof s47) && this.a.equals(((s47) obj).a)) {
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
