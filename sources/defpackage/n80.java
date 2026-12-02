package defpackage;

import android.os.Build;
public final class n80 implements xv7 {
    public static final n80 a = new Object();
    public static final ld4 b = ld4.c("packageName");
    public static final ld4 c = ld4.c("versionName");
    public static final ld4 d = ld4.c("appBuildVersion");
    public static final ld4 e = ld4.c("deviceManufacturer");
    public static final ld4 f = ld4.c("currentProcessDetails");
    public static final ld4 g = ld4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        fk fkVar = (fk) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, fkVar.a);
        yv7Var.a(c, fkVar.b);
        yv7Var.a(d, fkVar.c);
        yv7Var.a(e, Build.MANUFACTURER);
        yv7Var.a(f, fkVar.d);
        yv7Var.a(g, fkVar.e);
    }
}
