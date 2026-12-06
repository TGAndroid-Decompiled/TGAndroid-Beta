package defpackage;

import android.os.Build;
public final class t80 implements nx7 {
    public static final t80 a = new Object();
    public static final yd4 b = yd4.c("packageName");
    public static final yd4 c = yd4.c("versionName");
    public static final yd4 d = yd4.c("appBuildVersion");
    public static final yd4 e = yd4.c("deviceManufacturer");
    public static final yd4 f = yd4.c("currentProcessDetails");
    public static final yd4 g = yd4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        mk mkVar = (mk) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, mkVar.a);
        ox7Var.a(c, mkVar.b);
        ox7Var.a(d, mkVar.c);
        ox7Var.a(e, Build.MANUFACTURER);
        ox7Var.a(f, mkVar.d);
        ox7Var.a(g, mkVar.e);
    }
}
