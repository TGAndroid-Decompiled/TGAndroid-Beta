package defpackage;

import android.os.Build;
public final class r80 implements et7 {
    public static final r80 a = new Object();
    public static final vb4 b = vb4.c("appId");
    public static final vb4 c = vb4.c("deviceModel");
    public static final vb4 d = vb4.c("sessionSdkVersion");
    public static final vb4 e = vb4.c("osVersion");
    public static final vb4 f = vb4.c("logEnvironment");
    public static final vb4 g = vb4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        ss ssVar = (ss) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, ssVar.a);
        ft7Var.a(c, Build.MODEL);
        ft7Var.a(d, "3.0.8");
        ft7Var.a(e, Build.VERSION.RELEASE);
        ft7Var.a(f, zf6.LOG_ENVIRONMENT_PROD);
        ft7Var.a(g, ssVar.b);
    }
}
