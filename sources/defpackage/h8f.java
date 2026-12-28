package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class h8f {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static h8f c;
    public final k4i a;

    public h8f(k4i k4iVar) {
        this.a = k4iVar;
    }

    public final boolean a(kc0 kc0Var) {
        if (!TextUtils.isEmpty(kc0Var.c)) {
            this.a.getClass();
            if (kc0Var.f + kc0Var.e < (System.currentTimeMillis() / 1000) + 3600) {
                return true;
            }
            return false;
        }
        return true;
    }
}
