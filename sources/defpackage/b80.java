package defpackage;

import android.os.Build;
public final class b80 implements gv7 {
    public static final b80 a = new Object();
    public static final qc4 b = qc4.c("appId");
    public static final qc4 c = qc4.c("deviceModel");
    public static final qc4 d = qc4.c("sessionSdkVersion");
    public static final qc4 e = qc4.c("osVersion");
    public static final qc4 f = qc4.c("logEnvironment");
    public static final qc4 g = qc4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        rr rrVar = (rr) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, rrVar.a);
        hv7Var.a(c, Build.MODEL);
        hv7Var.a(d, "3.0.8");
        hv7Var.a(e, Build.VERSION.RELEASE);
        hv7Var.a(f, hh6.LOG_ENVIRONMENT_PROD);
        hv7Var.a(g, rrVar.b);
    }
}
