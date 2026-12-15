package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class dnc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static dnc c;
    public final wle a;

    public dnc(wle wleVar) {
        this.a = wleVar;
    }

    public final boolean a(rb0 rb0Var) {
        if (!TextUtils.isEmpty(rb0Var.c)) {
            this.a.getClass();
            if (rb0Var.f + rb0Var.e < (System.currentTimeMillis() / 1000) + 3600) {
                return true;
            }
            return false;
        }
        return true;
    }
}
