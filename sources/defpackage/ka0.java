package defpackage;

import android.os.Build;
public final class ka0 implements k68 {
    public static final ka0 a = new Object();
    public static final hj4 b = hj4.c("packageName");
    public static final hj4 c = hj4.c("versionName");
    public static final hj4 d = hj4.c("appBuildVersion");
    public static final hj4 e = hj4.c("deviceManufacturer");
    public static final hj4 f = hj4.c("currentProcessDetails");
    public static final hj4 g = hj4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        tl tlVar = (tl) obj;
        l68 l68Var = (l68) obj2;
        l68Var.a(b, tlVar.a);
        l68Var.a(c, tlVar.b);
        l68Var.a(d, tlVar.c);
        l68Var.a(e, Build.MANUFACTURER);
        l68Var.a(f, tlVar.d);
        l68Var.a(g, tlVar.e);
    }
}
