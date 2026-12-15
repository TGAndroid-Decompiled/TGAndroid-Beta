package defpackage;

import android.os.Build;
public final class a90 implements cz7 {
    public static final a90 a = new Object();
    public static final pe4 b = pe4.c("appId");
    public static final pe4 c = pe4.c("deviceModel");
    public static final pe4 d = pe4.c("sessionSdkVersion");
    public static final pe4 e = pe4.c("osVersion");
    public static final pe4 f = pe4.c("logEnvironment");
    public static final pe4 g = pe4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        rs rsVar = (rs) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.a(b, rsVar.a);
        dz7Var.a(c, Build.MODEL);
        dz7Var.a(d, "3.0.8");
        dz7Var.a(e, Build.VERSION.RELEASE);
        dz7Var.a(f, rk6.LOG_ENVIRONMENT_PROD);
        dz7Var.a(g, rsVar.b);
    }
}
