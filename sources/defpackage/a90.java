package defpackage;

import android.os.Build;
public final class a90 implements gz7 {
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
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, rsVar.a);
        hz7Var.a(c, Build.MODEL);
        hz7Var.a(d, "3.0.8");
        hz7Var.a(e, Build.VERSION.RELEASE);
        hz7Var.a(f, uk6.LOG_ENVIRONMENT_PROD);
        hz7Var.a(g, rsVar.b);
    }
}
