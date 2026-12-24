package defpackage;

import android.net.Uri;
public final class e67 {
    public static final String b;
    public final Uri a;

    static {
        String str = ayc.a;
        b = "0";
    }

    public e67(lo4 lo4Var) {
        this.a = (Uri) lo4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof e67) && this.a.equals(((e67) obj).a)) {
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
