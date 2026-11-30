package defpackage;

import android.os.Build;
public final class r70 implements cu7 {
    public static final r70 a = new Object();
    public static final ub4 b = ub4.c("appId");
    public static final ub4 c = ub4.c("deviceModel");
    public static final ub4 d = ub4.c("sessionSdkVersion");
    public static final ub4 e = ub4.c("osVersion");
    public static final ub4 f = ub4.c("logEnvironment");
    public static final ub4 g = ub4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        sr srVar = (sr) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, srVar.a);
        du7Var.a(c, Build.MODEL);
        du7Var.a(d, "3.0.8");
        du7Var.a(e, Build.VERSION.RELEASE);
        du7Var.a(f, jg6.LOG_ENVIRONMENT_PROD);
        du7Var.a(g, srVar.b);
    }
}
