package defpackage;

import android.os.Build;
public final class ia0 implements t68 {
    public static final ia0 a = new Object();
    public static final cj4 b = cj4.c("packageName");
    public static final cj4 c = cj4.c("versionName");
    public static final cj4 d = cj4.c("appBuildVersion");
    public static final cj4 e = cj4.c("deviceManufacturer");
    public static final cj4 f = cj4.c("currentProcessDetails");
    public static final cj4 g = cj4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        rl rlVar = (rl) obj;
        u68 u68Var = (u68) obj2;
        u68Var.a(b, rlVar.a);
        u68Var.a(c, rlVar.b);
        u68Var.a(d, rlVar.c);
        u68Var.a(e, Build.MANUFACTURER);
        u68Var.a(f, rlVar.d);
        u68Var.a(g, rlVar.e);
    }
}
