package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class ifa {
    public static final ifa a = new Object();
    public static final do4 b;

    static {
        s06 s06Var = new s06();
        s06Var.a(hfa.class, s80.a);
        s06Var.a(nfa.class, t80.a);
        s06Var.a(t83.class, q80.a);
        s06Var.a(fs.class, p80.a);
        s06Var.a(gk.class, o80.a);
        s06Var.a(ut8.class, r80.a);
        s06Var.d = true;
        b = new do4(s06Var, (byte) 10);
    }

    public static fs a(cl4 cl4Var) {
        String valueOf;
        cl4Var.a();
        Context context = cl4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        cl4Var.a();
        String str2 = cl4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        cl4Var.a();
        ut8 f = t4.f(context);
        cl4Var.a();
        return new fs(str2, new gk(packageName, str3, str, f, t4.c(context)));
    }
}
