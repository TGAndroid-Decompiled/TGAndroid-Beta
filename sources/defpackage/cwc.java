package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class cwc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static cwc c;
    public final bt7 a;

    public cwc(bt7 bt7Var) {
        this.a = bt7Var;
    }

    public final boolean a(cc0 cc0Var) {
        if (!TextUtils.isEmpty(cc0Var.c)) {
            this.a.getClass();
            if (cc0Var.f + cc0Var.e < (System.currentTimeMillis() / 1000) + 3600) {
                return true;
            }
            return false;
        }
        return true;
    }
}
