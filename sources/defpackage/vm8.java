package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class vm8 {
    public static final vm8 c;
    public final String a;
    public final um8 b;

    static {
        new vm8("");
        c = new vm8("preload");
    }

    public vm8(String str) {
        um8 um8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            um8Var = new um8();
        } else {
            um8Var = null;
        }
        this.b = um8Var;
    }

    public final synchronized LogSessionId a() {
        um8 um8Var;
        um8Var = this.b;
        um8Var.getClass();
        return um8Var.a;
    }
}
