package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class vq8 {
    public static final vq8 c;
    public final String a;
    public final uq8 b;

    static {
        new vq8("");
        c = new vq8("preload");
    }

    public vq8(String str) {
        uq8 uq8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            uq8Var = new uq8();
        } else {
            uq8Var = null;
        }
        this.b = uq8Var;
    }

    public final synchronized LogSessionId a() {
        uq8 uq8Var;
        uq8Var = this.b;
        uq8Var.getClass();
        return uq8Var.a;
    }
}
