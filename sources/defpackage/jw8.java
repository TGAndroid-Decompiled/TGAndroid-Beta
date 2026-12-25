package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class jw8 {
    public static final jw8 c;
    public final String a;
    public final iw8 b;

    static {
        new jw8("");
        c = new jw8("preload");
    }

    public jw8(String str) {
        iw8 iw8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            iw8Var = new iw8();
        } else {
            iw8Var = null;
        }
        this.b = iw8Var;
    }

    public final synchronized LogSessionId a() {
        iw8 iw8Var;
        iw8Var = this.b;
        iw8Var.getClass();
        return iw8Var.a;
    }
}
