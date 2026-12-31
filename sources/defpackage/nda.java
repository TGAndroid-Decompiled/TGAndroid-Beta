package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class nda {
    public static final nda a = new Object();
    public static final bn3 b;

    static {
        h06 h06Var = new h06();
        h06Var.a(mda.class, r90.a);
        h06Var.a(sda.class, s90.a);
        h06Var.a(f73.class, p90.a);
        h06Var.a(ft.class, o90.a);
        h06Var.a(gl.class, n90.a);
        h06Var.a(pt8.class, q90.a);
        h06Var.d = true;
        b = new bn3(h06Var, (byte) 14);
    }

    public static ft a(rk4 rk4Var) {
        String valueOf;
        rk4Var.a();
        Context context = rk4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        rk4Var.a();
        String str2 = rk4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        rk4Var.a();
        pt8 g = v4.g(context);
        rk4Var.a();
        return new ft(str2, new gl(packageName, str3, str, g, v4.d(context)));
    }
}
