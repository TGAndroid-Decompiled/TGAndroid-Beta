package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class uhe {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static uhe c;
    public final ju7 a;

    public uhe(ju7 ju7Var) {
        this.a = ju7Var;
    }

    public final boolean a(ad0 ad0Var) {
        if (!TextUtils.isEmpty(ad0Var.c)) {
            this.a.getClass();
            if (ad0Var.f + ad0Var.e < (System.currentTimeMillis() / 1000) + 3600) {
                return true;
            }
            return false;
        }
        return true;
    }
}
