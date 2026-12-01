package defpackage;

import android.os.Build;
public final class a80 implements dv7 {
    public static final a80 a = new Object();
    public static final pc4 b = pc4.c("packageName");
    public static final pc4 c = pc4.c("versionName");
    public static final pc4 d = pc4.c("appBuildVersion");
    public static final pc4 e = pc4.c("deviceManufacturer");
    public static final pc4 f = pc4.c("currentProcessDetails");
    public static final pc4 g = pc4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        xj xjVar = (xj) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, xjVar.a);
        ev7Var.a(c, xjVar.b);
        ev7Var.a(d, xjVar.c);
        ev7Var.a(e, Build.MANUFACTURER);
        ev7Var.a(f, xjVar.d);
        ev7Var.a(g, xjVar.e);
    }
}
