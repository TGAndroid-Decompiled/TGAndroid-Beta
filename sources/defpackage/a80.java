package defpackage;

import android.os.Build;
public final class a80 implements hv7 {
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
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, xjVar.a);
        iv7Var.a(c, xjVar.b);
        iv7Var.a(d, xjVar.c);
        iv7Var.a(e, Build.MANUFACTURER);
        iv7Var.a(f, xjVar.d);
        iv7Var.a(g, xjVar.e);
    }
}
