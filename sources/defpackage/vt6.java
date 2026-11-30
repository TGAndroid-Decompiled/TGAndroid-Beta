package defpackage;

import android.net.Uri;
public final class vt6 {
    public static final String b;
    public final Uri a;

    static {
        String str = xec.a;
        b = "0";
    }

    public vt6(ui4 ui4Var) {
        this.a = (Uri) ui4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof vt6) && this.a.equals(((vt6) obj).a)) {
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
