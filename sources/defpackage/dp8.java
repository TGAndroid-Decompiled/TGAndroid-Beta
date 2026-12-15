package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class dp8 {
    public static final dp8 c;
    public final String a;
    public final cp8 b;

    static {
        new dp8("");
        c = new dp8("preload");
    }

    public dp8(String str) {
        cp8 cp8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            cp8Var = new cp8();
        } else {
            cp8Var = null;
        }
        this.b = cp8Var;
    }

    public final synchronized LogSessionId a() {
        cp8 cp8Var;
        cp8Var = this.b;
        cp8Var.getClass();
        return cp8Var.a;
    }
}
