package defpackage;

import android.os.Build;
public final class k90 implements j58 {
    public static final k90 a = new Object();
    public static final fi4 b = fi4.c("packageName");
    public static final fi4 c = fi4.c("versionName");
    public static final fi4 d = fi4.c("appBuildVersion");
    public static final fi4 e = fi4.c("deviceManufacturer");
    public static final fi4 f = fi4.c("currentProcessDetails");
    public static final fi4 g = fi4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        tk tkVar = (tk) obj;
        k58 k58Var = (k58) obj2;
        k58Var.a(b, tkVar.a);
        k58Var.a(c, tkVar.b);
        k58Var.a(d, tkVar.c);
        k58Var.a(e, Build.MANUFACTURER);
        k58Var.a(f, tkVar.d);
        k58Var.a(g, tkVar.e);
    }
}
