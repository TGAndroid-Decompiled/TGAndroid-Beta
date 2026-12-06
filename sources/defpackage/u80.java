package defpackage;

import android.os.Build;
public final class u80 implements nx7 {
    public static final u80 a = new Object();
    public static final yd4 b = yd4.c("appId");
    public static final yd4 c = yd4.c("deviceModel");
    public static final yd4 d = yd4.c("sessionSdkVersion");
    public static final yd4 e = yd4.c("osVersion");
    public static final yd4 f = yd4.c("logEnvironment");
    public static final yd4 g = yd4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        ks ksVar = (ks) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, ksVar.a);
        ox7Var.a(c, Build.MODEL);
        ox7Var.a(d, "3.0.8");
        ox7Var.a(e, Build.VERSION.RELEASE);
        ox7Var.a(f, ri6.LOG_ENVIRONMENT_PROD);
        ox7Var.a(g, ksVar.b);
    }
}
