package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class ifa {
    public static final ifa a = new Object();
    public static final co4 b;

    static {
        r06 r06Var = new r06();
        r06Var.a(hfa.class, r80.a);
        r06Var.a(nfa.class, s80.a);
        r06Var.a(s83.class, p80.a);
        r06Var.a(es.class, o80.a);
        r06Var.a(fk.class, n80.a);
        r06Var.a(ut8.class, q80.a);
        r06Var.d = true;
        b = new co4(r06Var, (byte) 10);
    }

    public static es a(cl4 cl4Var) {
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
        return new es(str2, new fk(packageName, str3, str, f, t4.c(context)));
    }
}
