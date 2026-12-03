package defpackage;

import android.os.Build;
public final class o80 implements wv7 {
    public static final o80 a = new Object();
    public static final kd4 b = kd4.c("appId");
    public static final kd4 c = kd4.c("deviceModel");
    public static final kd4 d = kd4.c("sessionSdkVersion");
    public static final kd4 e = kd4.c("osVersion");
    public static final kd4 f = kd4.c("logEnvironment");
    public static final kd4 g = kd4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        es esVar = (es) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, esVar.a);
        xv7Var.a(c, Build.MODEL);
        xv7Var.a(d, "3.0.8");
        xv7Var.a(e, Build.VERSION.RELEASE);
        xv7Var.a(f, ai6.LOG_ENVIRONMENT_PROD);
        xv7Var.a(g, esVar.b);
    }
}
