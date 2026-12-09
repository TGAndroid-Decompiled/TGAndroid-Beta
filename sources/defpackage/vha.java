package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class vha {
    public static final vha a = new Object();
    public static final wr3 b;

    static {
        l26 l26Var = new l26();
        l26Var.a(uha.class, c90.a);
        l26Var.a(aia.class, d90.a);
        l26Var.a(c93.class, a90.a);
        l26Var.a(qs.class, z80.a);
        l26Var.a(sk.class, y80.a);
        l26Var.a(nw8.class, b90.a);
        l26Var.d = true;
        b = new wr3(l26Var, (byte) 13);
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
        nw8 g = t4.g(context);
        sl4Var.a();
        return new qs(str2, new sk(packageName, str3, str, g, t4.d(context)));
    }
}
