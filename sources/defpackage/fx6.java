package defpackage;

import android.net.Uri;
public final class fx6 {
    public static final String b;
    public final Uri a;

    static {
        String str = dkc.a;
        b = "0";
    }

    public fx6(xu4 xu4Var) {
        this.a = (Uri) xu4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof fx6) && this.a.equals(((fx6) obj).a)) {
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
