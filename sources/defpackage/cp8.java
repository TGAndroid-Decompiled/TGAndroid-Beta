package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class cp8 {
    public static final cp8 c;
    public final String a;
    public final bp8 b;

    static {
        new cp8("");
        c = new cp8("preload");
    }

    public cp8(String str) {
        bp8 bp8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            bp8Var = new bp8();
        } else {
            bp8Var = null;
        }
        this.b = bp8Var;
    }

    public final synchronized LogSessionId a() {
        bp8 bp8Var;
        bp8Var = this.b;
        bp8Var.getClass();
        return bp8Var.a;
    }
}
