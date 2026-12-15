package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class fp8 {
    public static final fp8 c;
    public final String a;
    public final ep8 b;

    static {
        new fp8("");
        c = new fp8("preload");
    }

    public fp8(String str) {
        ep8 ep8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            ep8Var = new ep8();
        } else {
            ep8Var = null;
        }
        this.b = ep8Var;
    }

    public final synchronized LogSessionId a() {
        ep8 ep8Var;
        ep8Var = this.b;
        ep8Var.getClass();
        return ep8Var.a;
    }
}
