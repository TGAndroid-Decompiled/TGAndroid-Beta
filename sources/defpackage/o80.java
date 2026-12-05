package defpackage;

import android.os.Build;
public final class o80 implements gx7 {
    public static final o80 a = new Object();
    public static final ud4 b = ud4.c("packageName");
    public static final ud4 c = ud4.c("versionName");
    public static final ud4 d = ud4.c("appBuildVersion");
    public static final ud4 e = ud4.c("deviceManufacturer");
    public static final ud4 f = ud4.c("currentProcessDetails");
    public static final ud4 g = ud4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        gk gkVar = (gk) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, gkVar.a);
        hx7Var.a(c, gkVar.b);
        hx7Var.a(d, gkVar.c);
        hx7Var.a(e, Build.MANUFACTURER);
        hx7Var.a(f, gkVar.d);
        hx7Var.a(g, gkVar.e);
    }
}
