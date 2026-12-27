package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class ex8 {
    public static final ex8 c;
    public final String a;
    public final dx8 b;

    static {
        new ex8("");
        c = new ex8("preload");
    }

    public ex8(String str) {
        dx8 dx8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            dx8Var = new dx8();
        } else {
            dx8Var = null;
        }
        this.b = dx8Var;
    }

    public final synchronized LogSessionId a() {
        dx8 dx8Var;
        dx8Var = this.b;
        dx8Var.getClass();
        return dx8Var.a;
    }
}
