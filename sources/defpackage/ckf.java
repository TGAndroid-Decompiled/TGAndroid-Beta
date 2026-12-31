package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class ckf {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static ckf c;
    public final jri a;

    public ckf(jri jriVar) {
        this.a = jriVar;
    }

    public final boolean a(fc0 fc0Var) {
        if (!TextUtils.isEmpty(fc0Var.c)) {
            this.a.getClass();
            if (fc0Var.f + fc0Var.e < (System.currentTimeMillis() / 1000) + 3600) {
                return true;
            }
            return false;
        }
        return true;
    }
}
