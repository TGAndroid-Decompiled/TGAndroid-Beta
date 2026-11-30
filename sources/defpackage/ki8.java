package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class ki8 {
    public static final ki8 c;
    public final String a;
    public final ji8 b;

    static {
        new ki8("");
        c = new ki8("preload");
    }

    public ki8(String str) {
        ji8 ji8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            ji8Var = new ji8();
        } else {
            ji8Var = null;
        }
        this.b = ji8Var;
    }

    public final synchronized LogSessionId a() {
        ji8 ji8Var;
        ji8Var = this.b;
        ji8Var.getClass();
        return ji8Var.a;
    }
}
