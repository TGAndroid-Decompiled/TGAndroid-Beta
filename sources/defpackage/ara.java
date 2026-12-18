package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class ara {
    public static final ara a = new Object();
    public static final ah3 b;

    static {
        o86 o86Var = new o86();
        o86Var.a(zqa.class, o90.a);
        o86Var.a(fra.class, p90.a);
        o86Var.a(ua3.class, m90.a);
        o86Var.a(ss.class, l90.a);
        o86Var.a(tk.class, k90.a);
        o86Var.a(c49.class, n90.a);
        o86Var.d = true;
        b = new ah3(o86Var);
    }

    public static ss a(aq4 aq4Var) {
        String valueOf;
        aq4Var.a();
        Context context = aq4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        aq4Var.a();
        String str2 = aq4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        aq4Var.a();
        c49 g = t4.g(context);
        aq4Var.a();
        return new ss(str2, new tk(packageName, str3, str, g, t4.d(context)));
    }
}
