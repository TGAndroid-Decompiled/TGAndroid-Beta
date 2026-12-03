package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class nl8 {
    public static final nl8 c;
    public final String a;
    public final ml8 b;

    static {
        new nl8("");
        c = new nl8("preload");
    }

    public nl8(String str) {
        ml8 ml8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            ml8Var = new ml8();
        } else {
            ml8Var = null;
        }
        this.b = ml8Var;
    }

    public final synchronized LogSessionId a() {
        ml8 ml8Var;
        ml8Var = this.b;
        ml8Var.getClass();
        return ml8Var.a;
    }
}
