package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class ica {
    public static final ica a = new Object();
    public static final hk4 b;

    static {
        wx5 wx5Var = new wx5();
        wx5Var.a(hca.class, u70.a);
        wx5Var.a(nca.class, v70.a);
        wx5Var.a(c73.class, s70.a);
        wx5Var.a(sr.class, r70.a);
        wx5Var.a(xj.class, q70.a);
        wx5Var.a(sq8.class, t70.a);
        wx5Var.d = true;
        b = new hk4(wx5Var, (byte) 10);
    }

    public static sr a(gj4 gj4Var) {
        String valueOf;
        gj4Var.a();
        Context context = gj4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        gj4Var.a();
        String str2 = gj4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        gj4Var.a();
        sq8 f = t4.f(context);
        gj4Var.a();
        return new sr(str2, new xj(packageName, str3, str, f, t4.c(context)));
    }
}
