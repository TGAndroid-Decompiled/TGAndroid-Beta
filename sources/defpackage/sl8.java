package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class sl8 {
    public static final sl8 c;
    public final String a;
    public final rl8 b;

    static {
        new sl8("");
        c = new sl8("preload");
    }

    public sl8(String str) {
        rl8 rl8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            rl8Var = new rl8();
        } else {
            rl8Var = null;
        }
        this.b = rl8Var;
    }

    public final synchronized LogSessionId a() {
        rl8 rl8Var;
        rl8Var = this.b;
        rl8Var.getClass();
        return rl8Var.a;
    }
}
