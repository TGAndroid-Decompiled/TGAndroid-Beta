package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class hfa {
    public static final hfa a = new Object();
    public static final bo4 b;

    static {
        q06 q06Var = new q06();
        q06Var.a(gfa.class, r80.a);
        q06Var.a(mfa.class, s80.a);
        q06Var.a(s83.class, p80.a);
        q06Var.a(es.class, o80.a);
        q06Var.a(fk.class, n80.a);
        q06Var.a(tt8.class, q80.a);
        q06Var.d = true;
        b = new bo4(q06Var, (byte) 10);
    }

    public static es a(bl4 bl4Var) {
        String valueOf;
        bl4Var.a();
        Context context = bl4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        bl4Var.a();
        String str2 = bl4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        bl4Var.a();
        tt8 f = t4.f(context);
        bl4Var.a();
        return new es(str2, new fk(packageName, str3, str, f, t4.c(context)));
    }
}
