package defpackage;

import android.os.Build;
public final class la0 implements k68 {
    public static final la0 a = new Object();
    public static final hj4 b = hj4.c("appId");
    public static final hj4 c = hj4.c("deviceModel");
    public static final hj4 d = hj4.c("sessionSdkVersion");
    public static final hj4 e = hj4.c("osVersion");
    public static final hj4 f = hj4.c("logEnvironment");
    public static final hj4 g = hj4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        tt ttVar = (tt) obj;
        l68 l68Var = (l68) obj2;
        l68Var.a(b, ttVar.a);
        l68Var.a(c, Build.MODEL);
        l68Var.a(d, "3.0.8");
        l68Var.a(e, Build.VERSION.RELEASE);
        l68Var.a(f, hr6.LOG_ENVIRONMENT_PROD);
        l68Var.a(g, ttVar.b);
    }
}
