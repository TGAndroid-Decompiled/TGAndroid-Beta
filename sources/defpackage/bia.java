package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class bia {
    public static final bia a = new Object();
    public static final yd3 b;

    static {
        r36 r36Var = new r36();
        r36Var.a(aia.class, w90.a);
        r36Var.a(gia.class, x90.a);
        r36Var.a(t83.class, u90.a);
        r36Var.a(dt.class, t90.a);
        r36Var.a(el.class, s90.a);
        r36Var.a(yw8.class, v90.a);
        r36Var.d = true;
        b = new yd3(r36Var, (byte) 21);
    }

    public static dt a(dn4 dn4Var) {
        String valueOf;
        dn4Var.a();
        Context context = dn4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        dn4Var.a();
        String str2 = dn4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        dn4Var.a();
        yw8 g = t4.g(context);
        dn4Var.a();
        return new dt(str2, new el(packageName, str3, str, g, t4.d(context)));
    }
}
