package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class aja {
    public static final aja a = new Object();
    public static final wl4 b;

    static {
        h36 h36Var = new h36();
        h36Var.a(zia.class, d90.a);
        h36Var.a(fja.class, e90.a);
        h36Var.a(o93.class, b90.a);
        h36Var.a(rs.class, a90.a);
        h36Var.a(sk.class, z80.a);
        h36Var.a(gx8.class, c90.a);
        h36Var.d = true;
        b = new wl4(h36Var, (byte) 12);
    }

    public static rs a(im4 im4Var) {
        String valueOf;
        im4Var.a();
        Context context = im4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        im4Var.a();
        String str2 = im4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        im4Var.a();
        gx8 g = t4.g(context);
        im4Var.a();
        return new rs(str2, new sk(packageName, str3, str, g, t4.d(context)));
    }
}
