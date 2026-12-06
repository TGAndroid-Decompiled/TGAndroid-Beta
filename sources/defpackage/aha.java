package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class aha {
    public static final aha a = new Object();
    public static final kt4 b;

    static {
        g16 g16Var = new g16();
        g16Var.a(zga.class, x80.a);
        g16Var.a(fha.class, y80.a);
        g16Var.a(x83.class, v80.a);
        g16Var.a(ks.class, u80.a);
        g16Var.a(mk.class, t80.a);
        g16Var.a(iv8.class, w80.a);
        g16Var.d = true;
        b = new kt4(g16Var, (byte) 8);
    }

    public static ks a(ol4 ol4Var) {
        String valueOf;
        ol4Var.a();
        Context context = ol4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        ol4Var.a();
        String str2 = ol4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        ol4Var.a();
        iv8 g = t4.g(context);
        ol4Var.a();
        return new ks(str2, new mk(packageName, str3, str, g, t4.d(context)));
    }
}
