package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class cn8 {
    public static final cn8 c;
    public final String a;
    public final bn8 b;

    static {
        new cn8("");
        c = new cn8("preload");
    }

    public cn8(String str) {
        bn8 bn8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            bn8Var = new bn8();
        } else {
            bn8Var = null;
        }
        this.b = bn8Var;
    }

    public final synchronized LogSessionId a() {
        bn8 bn8Var;
        bn8Var = this.b;
        bn8Var.getClass();
        return bn8Var.a;
    }
}
