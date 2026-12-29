package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class vja {
    public static final vja a = new Object();
    public static final zd3 b;

    static {
        s36 s36Var = new s36();
        s36Var.a(uja.class, w90.a);
        s36Var.a(aka.class, x90.a);
        s36Var.a(u83.class, u90.a);
        s36Var.a(dt.class, t90.a);
        s36Var.a(el.class, s90.a);
        s36Var.a(py8.class, v90.a);
        s36Var.d = true;
        b = new zd3(s36Var, (byte) 21);
    }

    public static dt a(en4 en4Var) {
        String valueOf;
        en4Var.a();
        Context context = en4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        en4Var.a();
        String str2 = en4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        en4Var.a();
        py8 g = t4.g(context);
        en4Var.a();
        return new dt(str2, new el(packageName, str3, str, g, t4.d(context)));
    }
}
