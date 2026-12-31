package defpackage;

import android.os.Build;
public final class n90 implements lw7 {
    public static final n90 a = new Object();
    public static final hd4 b = hd4.c("packageName");
    public static final hd4 c = hd4.c("versionName");
    public static final hd4 d = hd4.c("appBuildVersion");
    public static final hd4 e = hd4.c("deviceManufacturer");
    public static final hd4 f = hd4.c("currentProcessDetails");
    public static final hd4 g = hd4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        gl glVar = (gl) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, glVar.a);
        mw7Var.a(c, glVar.b);
        mw7Var.a(d, glVar.c);
        mw7Var.a(e, Build.MANUFACTURER);
        mw7Var.a(f, glVar.d);
        mw7Var.a(g, glVar.e);
    }
}
