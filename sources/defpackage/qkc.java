package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class qkc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static qkc c;
    public final fje a;

    public qkc(fje fjeVar) {
        this.a = fjeVar;
    }

    public final boolean a(lb0 lb0Var) {
        if (!TextUtils.isEmpty(lb0Var.c)) {
            this.a.getClass();
            if (lb0Var.f + lb0Var.e < (System.currentTimeMillis() / 1000) + 3600) {
                return true;
            }
            return false;
        }
        return true;
    }
}
