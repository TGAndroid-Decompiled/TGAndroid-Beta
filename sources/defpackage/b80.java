package defpackage;

import android.os.Build;
public final class b80 implements dv7 {
    public static final b80 a = new Object();
    public static final pc4 b = pc4.c("appId");
    public static final pc4 c = pc4.c("deviceModel");
    public static final pc4 d = pc4.c("sessionSdkVersion");
    public static final pc4 e = pc4.c("osVersion");
    public static final pc4 f = pc4.c("logEnvironment");
    public static final pc4 g = pc4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        rr rrVar = (rr) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, rrVar.a);
        ev7Var.a(c, Build.MODEL);
        ev7Var.a(d, "3.0.8");
        ev7Var.a(e, Build.VERSION.RELEASE);
        ev7Var.a(f, gh6.LOG_ENVIRONMENT_PROD);
        ev7Var.a(g, rrVar.b);
    }
}
