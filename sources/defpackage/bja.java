package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class bja {
    public static final bja a = new Object();
    public static final xl4 b;

    static {
        i36 i36Var = new i36();
        i36Var.a(aja.class, d90.a);
        i36Var.a(gja.class, e90.a);
        i36Var.a(o93.class, b90.a);
        i36Var.a(rs.class, a90.a);
        i36Var.a(sk.class, z80.a);
        i36Var.a(hx8.class, c90.a);
        i36Var.d = true;
        b = new xl4(i36Var, (byte) 12);
    }

    public static rs a(jm4 jm4Var) {
        String valueOf;
        jm4Var.a();
        Context context = jm4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        jm4Var.a();
        String str2 = jm4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        jm4Var.a();
        hx8 g = t4.g(context);
        jm4Var.a();
        return new rs(str2, new sk(packageName, str3, str, g, t4.d(context)));
    }
}
