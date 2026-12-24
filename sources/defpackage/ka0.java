package defpackage;

import android.os.Build;
public final class ka0 implements y68 {
    public static final ka0 a = new Object();
    public static final jj4 b = jj4.c("packageName");
    public static final jj4 c = jj4.c("versionName");
    public static final jj4 d = jj4.c("appBuildVersion");
    public static final jj4 e = jj4.c("deviceManufacturer");
    public static final jj4 f = jj4.c("currentProcessDetails");
    public static final jj4 g = jj4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        tl tlVar = (tl) obj;
        z68 z68Var = (z68) obj2;
        z68Var.a(b, tlVar.a);
        z68Var.a(c, tlVar.b);
        z68Var.a(d, tlVar.c);
        z68Var.a(e, Build.MANUFACTURER);
        z68Var.a(f, tlVar.d);
        z68Var.a(g, tlVar.e);
    }
}
