package defpackage;

import android.os.Build;
public final class r70 implements us7 {
    public static final r70 a = new Object();
    public static final ob4 b = ob4.c("appId");
    public static final ob4 c = ob4.c("deviceModel");
    public static final ob4 d = ob4.c("sessionSdkVersion");
    public static final ob4 e = ob4.c("osVersion");
    public static final ob4 f = ob4.c("logEnvironment");
    public static final ob4 g = ob4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        sr srVar = (sr) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, srVar.a);
        vs7Var.a(c, Build.MODEL);
        vs7Var.a(d, "3.0.8");
        vs7Var.a(e, Build.VERSION.RELEASE);
        vs7Var.a(f, ef6.LOG_ENVIRONMENT_PROD);
        vs7Var.a(g, srVar.b);
    }
}
