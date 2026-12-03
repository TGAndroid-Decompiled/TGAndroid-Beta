package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class tic {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static tic c;
    public final khe a;

    public tic(khe kheVar) {
        this.a = kheVar;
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
