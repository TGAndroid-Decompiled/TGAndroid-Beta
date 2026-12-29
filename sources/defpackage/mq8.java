package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class mq8 {
    public static final mq8 c;
    public final String a;
    public final lq8 b;

    static {
        new mq8("");
        c = new mq8("preload");
    }

    public mq8(String str) {
        lq8 lq8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            lq8Var = new lq8();
        } else {
            lq8Var = null;
        }
        this.b = lq8Var;
    }

    public final synchronized LogSessionId a() {
        lq8 lq8Var;
        lq8Var = this.b;
        lq8Var.getClass();
        return lq8Var.a;
    }
}
