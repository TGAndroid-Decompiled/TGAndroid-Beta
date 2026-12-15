package defpackage;

import android.os.Build;
public final class a90 implements iz7 {
    public static final a90 a = new Object();
    public static final se4 b = se4.c("appId");
    public static final se4 c = se4.c("deviceModel");
    public static final se4 d = se4.c("sessionSdkVersion");
    public static final se4 e = se4.c("osVersion");
    public static final se4 f = se4.c("logEnvironment");
    public static final se4 g = se4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        rs rsVar = (rs) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, rsVar.a);
        jz7Var.a(c, Build.MODEL);
        jz7Var.a(d, "3.0.8");
        jz7Var.a(e, Build.VERSION.RELEASE);
        jz7Var.a(f, wk6.LOG_ENVIRONMENT_PROD);
        jz7Var.a(g, rsVar.b);
    }
}
