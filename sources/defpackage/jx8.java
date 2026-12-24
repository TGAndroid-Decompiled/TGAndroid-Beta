package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class jx8 {
    public static final jx8 c;
    public final String a;
    public final ix8 b;

    static {
        new jx8("");
        c = new jx8("preload");
    }

    public jx8(String str) {
        ix8 ix8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            ix8Var = new ix8();
        } else {
            ix8Var = null;
        }
        this.b = ix8Var;
    }

    public final synchronized LogSessionId a() {
        ix8 ix8Var;
        ix8Var = this.b;
        ix8Var.getClass();
        return ix8Var.a;
    }
}
