package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class uk8 {
    public static final uk8 c;
    public final String a;
    public final tk8 b;

    static {
        new uk8("");
        c = new uk8("preload");
    }

    public uk8(String str) {
        tk8 tk8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            tk8Var = new tk8();
        } else {
            tk8Var = null;
        }
        this.b = tk8Var;
    }

    public final synchronized LogSessionId a() {
        tk8 tk8Var;
        tk8Var = this.b;
        tk8Var.getClass();
        return tk8Var.a;
    }
}
