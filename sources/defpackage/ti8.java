package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class ti8 {
    public static final ti8 c;
    public final String a;
    public final si8 b;

    static {
        new ti8("");
        c = new ti8("preload");
    }

    public ti8(String str) {
        si8 si8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            si8Var = new si8();
        } else {
            si8Var = null;
        }
        this.b = si8Var;
    }

    public final synchronized LogSessionId a() {
        si8 si8Var;
        si8Var = this.b;
        si8Var.getClass();
        return si8Var.a;
    }
}
