package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class pga {
    public static final pga a = new Object();
    public static final yi4 b;

    static {
        b16 b16Var = new b16();
        b16Var.a(oga.class, s80.a);
        b16Var.a(uga.class, t80.a);
        b16Var.a(s83.class, q80.a);
        b16Var.a(fs.class, p80.a);
        b16Var.a(gk.class, o80.a);
        b16Var.a(dv8.class, r80.a);
        b16Var.d = true;
        b = new yi4(b16Var, (byte) 12);
    }

    public static fs a(ml4 ml4Var) {
        String valueOf;
        ml4Var.a();
        Context context = ml4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        ml4Var.a();
        String str2 = ml4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        ml4Var.a();
        dv8 f = t4.f(context);
        ml4Var.a();
        return new fs(str2, new gk(packageName, str3, str, f, t4.c(context)));
    }
}
