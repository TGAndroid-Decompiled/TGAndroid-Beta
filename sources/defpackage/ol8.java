package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class ol8 {
    public static final ol8 c;
    public final String a;
    public final nl8 b;

    static {
        new ol8("");
        c = new ol8("preload");
    }

    public ol8(String str) {
        nl8 nl8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            nl8Var = new nl8();
        } else {
            nl8Var = null;
        }
        this.b = nl8Var;
    }

    public final synchronized LogSessionId a() {
        nl8 nl8Var;
        nl8Var = this.b;
        nl8Var.getClass();
        return nl8Var.a;
    }
}
