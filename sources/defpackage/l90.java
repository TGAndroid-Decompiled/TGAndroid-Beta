package defpackage;

import android.os.Build;
public final class l90 implements j58 {
    public static final l90 a = new Object();
    public static final fi4 b = fi4.c("appId");
    public static final fi4 c = fi4.c("deviceModel");
    public static final fi4 d = fi4.c("sessionSdkVersion");
    public static final fi4 e = fi4.c("osVersion");
    public static final fi4 f = fi4.c("logEnvironment");
    public static final fi4 g = fi4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        ss ssVar = (ss) obj;
        k58 k58Var = (k58) obj2;
        k58Var.a(b, ssVar.a);
        k58Var.a(c, Build.MODEL);
        k58Var.a(d, "3.0.8");
        k58Var.a(e, Build.VERSION.RELEASE);
        k58Var.a(f, bq6.LOG_ENVIRONMENT_PROD);
        k58Var.a(g, ssVar.b);
    }
}
