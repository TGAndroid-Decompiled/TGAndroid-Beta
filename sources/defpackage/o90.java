package defpackage;

import android.os.Build;
public final class o90 implements lw7 {
    public static final o90 a = new Object();
    public static final hd4 b = hd4.c("appId");
    public static final hd4 c = hd4.c("deviceModel");
    public static final hd4 d = hd4.c("sessionSdkVersion");
    public static final hd4 e = hd4.c("osVersion");
    public static final hd4 f = hd4.c("logEnvironment");
    public static final hd4 g = hd4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        ft ftVar = (ft) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, ftVar.a);
        mw7Var.a(c, Build.MODEL);
        mw7Var.a(d, "3.0.8");
        mw7Var.a(e, Build.VERSION.RELEASE);
        mw7Var.a(f, ai6.LOG_ENVIRONMENT_PROD);
        mw7Var.a(g, ftVar.b);
    }
}
