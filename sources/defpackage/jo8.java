package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class jo8 {
    public static final jo8 c;
    public final String a;
    public final io8 b;

    static {
        new jo8("");
        c = new jo8("preload");
    }

    public jo8(String str) {
        io8 io8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            io8Var = new io8();
        } else {
            io8Var = null;
        }
        this.b = io8Var;
    }

    public final synchronized LogSessionId a() {
        io8 io8Var;
        io8Var = this.b;
        io8Var.getClass();
        return io8Var.a;
    }
}
