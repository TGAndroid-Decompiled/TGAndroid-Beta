package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class sj8 {
    public static final sj8 c;
    public final String a;
    public final rj8 b;

    static {
        new sj8("");
        c = new sj8("preload");
    }

    public sj8(String str) {
        rj8 rj8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            rj8Var = new rj8();
        } else {
            rj8Var = null;
        }
        this.b = rj8Var;
    }

    public final synchronized LogSessionId a() {
        rj8 rj8Var;
        rj8Var = this.b;
        rj8Var.getClass();
        return rj8Var.a;
    }
}
