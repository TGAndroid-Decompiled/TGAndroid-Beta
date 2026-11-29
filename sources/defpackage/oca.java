package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class oca {
    public static final oca a = new Object();
    public static final dj4 b;

    static {
        ry5 ry5Var = new ry5();
        ry5Var.a(nca.class, u80.a);
        ry5Var.a(tca.class, v80.a);
        ry5Var.a(b83.class, s80.a);
        ry5Var.a(ss.class, r80.a);
        ry5Var.a(yk.class, q80.a);
        ry5Var.a(zq8.class, t80.a);
        ry5Var.d = true;
        b = new dj4(ry5Var, (byte) 10);
    }

    public static ss a(oj4 oj4Var) {
        String valueOf;
        oj4Var.a();
        Context context = oj4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        oj4Var.a();
        String str2 = oj4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        oj4Var.a();
        zq8 f = t4.f(context);
        oj4Var.a();
        return new ss(str2, new yk(packageName, str3, str, f, t4.c(context)));
    }
}
