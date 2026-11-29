package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class vfc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static vfc c;
    public final dee a;

    public vfc(dee deeVar) {
        this.a = deeVar;
    }

    public final boolean a(ib0 ib0Var) {
        if (!TextUtils.isEmpty(ib0Var.c)) {
            this.a.getClass();
            if (ib0Var.f + ib0Var.e < (System.currentTimeMillis() / 1000) + 3600) {
                return true;
            }
            return false;
        }
        return true;
    }
}
