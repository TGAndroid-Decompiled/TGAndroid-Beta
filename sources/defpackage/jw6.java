package defpackage;

import android.net.Uri;
public final class jw6 {
    public static final String b;
    public final Uri a;

    static {
        String str = pjf.a;
        b = "0";
    }

    public jw6(lh3 lh3Var) {
        this.a = (Uri) lh3Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof jw6) && this.a.equals(((jw6) obj).a)) {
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
