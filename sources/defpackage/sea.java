package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class sea {
    public static final sea a = new Object();
    public static final uh4 b;

    static {
        xz5 xz5Var = new xz5();
        xz5Var.a(rea.class, e80.a);
        xz5Var.a(xea.class, f80.a);
        xz5Var.a(z73.class, c80.a);
        xz5Var.a(rr.class, b80.a);
        xz5Var.a(xj.class, a80.a);
        xz5Var.a(et8.class, d80.a);
        xz5Var.d = true;
        b = new uh4(xz5Var, (byte) 12);
    }

    public static rr a(ik4 ik4Var) {
        String valueOf;
        ik4Var.a();
        Context context = ik4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        ik4Var.a();
        String str2 = ik4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        ik4Var.a();
        et8 f = t4.f(context);
        ik4Var.a();
        return new rr(str2, new xj(packageName, str3, str, f, t4.c(context)));
    }
}
