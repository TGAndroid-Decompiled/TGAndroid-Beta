package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class uic {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static uic c;
    public final lhe a;

    public uic(lhe lheVar) {
        this.a = lheVar;
    }

    public final boolean a(fb0 fb0Var) {
        if (!TextUtils.isEmpty(fb0Var.c)) {
            this.a.getClass();
            if (fb0Var.f + fb0Var.e < (System.currentTimeMillis() / 1000) + 3600) {
                return true;
            }
            return false;
        }
        return true;
    }
}
