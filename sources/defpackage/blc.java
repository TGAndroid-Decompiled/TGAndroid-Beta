package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class blc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static blc c;
    public final rje a;

    public blc(rje rjeVar) {
        this.a = rjeVar;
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
