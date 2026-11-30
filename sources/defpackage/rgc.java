package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class rgc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static rgc c;
    public final jfe a;

    public rgc(jfe jfeVar) {
        this.a = jfeVar;
    }

    public final boolean a(ia0 ia0Var) {
        if (!TextUtils.isEmpty(ia0Var.c)) {
            this.a.getClass();
            if (ia0Var.f + ia0Var.e < (System.currentTimeMillis() / 1000) + 3600) {
                return true;
            }
            return false;
        }
        return true;
    }
}
