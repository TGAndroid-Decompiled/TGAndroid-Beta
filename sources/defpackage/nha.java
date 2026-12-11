package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class nha {
    public static final nha a = new Object();
    public static final dd3 b;

    static {
        j26 j26Var = new j26();
        j26Var.a(mha.class, c90.a);
        j26Var.a(sha.class, d90.a);
        j26Var.a(a93.class, a90.a);
        j26Var.a(qs.class, z80.a);
        j26Var.a(rk.class, y80.a);
        j26Var.a(ew8.class, b90.a);
        j26Var.d = true;
        b = new dd3(j26Var, (byte) 16);
    }

    public static qs a(sl4 sl4Var) {
        String valueOf;
        sl4Var.a();
        Context context = sl4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        sl4Var.a();
        String str2 = sl4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        sl4Var.a();
        ew8 g = t4.g(context);
        sl4Var.a();
        return new qs(str2, new rk(packageName, str3, str, g, t4.d(context)));
    }
}
