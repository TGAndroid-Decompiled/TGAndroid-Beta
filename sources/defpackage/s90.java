package defpackage;

import android.os.Build;
public final class s90 implements s08 {
    public static final s90 a = new Object();
    public static final lf4 b = lf4.c("packageName");
    public static final lf4 c = lf4.c("versionName");
    public static final lf4 d = lf4.c("appBuildVersion");
    public static final lf4 e = lf4.c("deviceManufacturer");
    public static final lf4 f = lf4.c("currentProcessDetails");
    public static final lf4 g = lf4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        el elVar = (el) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, elVar.a);
        t08Var.a(c, elVar.b);
        t08Var.a(d, elVar.c);
        t08Var.a(e, Build.MANUFACTURER);
        t08Var.a(f, elVar.d);
        t08Var.a(g, elVar.e);
    }
}
