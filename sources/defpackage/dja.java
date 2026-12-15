package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class dja {
    public static final dja a = new Object();
    public static final xl4 b;

    static {
        k36 k36Var = new k36();
        k36Var.a(cja.class, d90.a);
        k36Var.a(ija.class, e90.a);
        k36Var.a(o93.class, b90.a);
        k36Var.a(rs.class, a90.a);
        k36Var.a(sk.class, z80.a);
        k36Var.a(jx8.class, c90.a);
        k36Var.d = true;
        b = new xl4(k36Var, (byte) 12);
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
        jx8 g = t4.g(context);
        jm4Var.a();
        return new rs(str2, new sk(packageName, str3, str, g, t4.d(context)));
    }
}
