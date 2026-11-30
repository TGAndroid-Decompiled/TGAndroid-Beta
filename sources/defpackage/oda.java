package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class oda {
    public static final oda a = new Object();
    public static final bj4 b;

    static {
        zy5 zy5Var = new zy5();
        zy5Var.a(nda.class, u70.a);
        zy5Var.a(tda.class, v70.a);
        zy5Var.a(f73.class, s70.a);
        zy5Var.a(sr.class, r70.a);
        zy5Var.a(yj.class, q70.a);
        zy5Var.a(as8.class, t70.a);
        zy5Var.d = true;
        b = new bj4(zy5Var, (byte) 10);
    }

    public static sr a(mj4 mj4Var) {
        String valueOf;
        mj4Var.a();
        Context context = mj4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        mj4Var.a();
        String str2 = mj4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        mj4Var.a();
        as8 f = t4.f(context);
        mj4Var.a();
        return new sr(str2, new yj(packageName, str3, str, f, t4.c(context)));
    }
}
