package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class oyc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static oyc c;
    public final nu7 a;

    public oyc(nu7 nu7Var) {
        this.a = nu7Var;
    }

    public final boolean a(cd0 cd0Var) {
        if (!TextUtils.isEmpty(cd0Var.c)) {
            this.a.getClass();
            if (cd0Var.f + cd0Var.e < (System.currentTimeMillis() / 1000) + 3600) {
                return true;
            }
            return false;
        }
        return true;
    }
}
