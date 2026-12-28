package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class uo8 {
    public static final uo8 c;
    public final String a;
    public final to8 b;

    static {
        new uo8("");
        c = new uo8("preload");
    }

    public uo8(String str) {
        to8 to8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            to8Var = new to8();
        } else {
            to8Var = null;
        }
        this.b = to8Var;
    }

    public final synchronized LogSessionId a() {
        to8 to8Var;
        to8Var = this.b;
        to8Var.getClass();
        return to8Var.a;
    }
}
