package defpackage;

import android.os.Build;
public final class q70 implements cu7 {
    public static final q70 a = new Object();
    public static final ub4 b = ub4.c("packageName");
    public static final ub4 c = ub4.c("versionName");
    public static final ub4 d = ub4.c("appBuildVersion");
    public static final ub4 e = ub4.c("deviceManufacturer");
    public static final ub4 f = ub4.c("currentProcessDetails");
    public static final ub4 g = ub4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        yj yjVar = (yj) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, yjVar.a);
        du7Var.a(c, yjVar.b);
        du7Var.a(d, yjVar.c);
        du7Var.a(e, Build.MANUFACTURER);
        du7Var.a(f, yjVar.d);
        du7Var.a(g, yjVar.e);
    }
}
