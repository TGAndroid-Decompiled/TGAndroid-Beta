package defpackage;

import android.net.Uri;
public final class pu6 {
    public static final String b;
    public final Uri a;

    static {
        String str = ifc.a;
        b = "0";
    }

    public pu6(tk3 tk3Var) {
        this.a = (Uri) tk3Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof pu6) && this.a.equals(((pu6) obj).a)) {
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
