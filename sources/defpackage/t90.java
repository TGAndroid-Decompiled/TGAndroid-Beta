package defpackage;

import android.os.Build;
public final class t90 implements s08 {
    public static final t90 a = new Object();
    public static final lf4 b = lf4.c("appId");
    public static final lf4 c = lf4.c("deviceModel");
    public static final lf4 d = lf4.c("sessionSdkVersion");
    public static final lf4 e = lf4.c("osVersion");
    public static final lf4 f = lf4.c("logEnvironment");
    public static final lf4 g = lf4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        dt dtVar = (dt) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, dtVar.a);
        t08Var.a(c, Build.MODEL);
        t08Var.a(d, "3.0.8");
        t08Var.a(e, Build.VERSION.RELEASE);
        t08Var.a(f, rl6.LOG_ENVIRONMENT_PROD);
        t08Var.a(g, dtVar.b);
    }
}
