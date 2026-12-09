package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class klc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static klc c;
    public final yje a;

    public klc(yje yjeVar) {
        this.a = yjeVar;
    }

    public final boolean a(qb0 qb0Var) {
        if (!TextUtils.isEmpty(qb0Var.c)) {
            this.a.getClass();
            if (qb0Var.f + qb0Var.e < (System.currentTimeMillis() / 1000) + 3600) {
                return true;
            }
            return false;
        }
        return true;
    }
}
