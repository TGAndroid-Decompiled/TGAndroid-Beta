package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class jsa {
    public static final jsa a = new Object();
    public static final bl3 b;

    static {
        o96 o96Var = new o96();
        o96Var.c(isa.class, ma0.a);
        o96Var.c(osa.class, na0.a);
        o96Var.c(qb3.class, ka0.a);
        o96Var.c(rt.class, ja0.a);
        o96Var.c(rl.class, ia0.a);
        o96Var.c(m59.class, la0.a);
        o96Var.d = true;
        b = new bl3(o96Var, (byte) 14);
    }

    public static rt a(yq4 yq4Var) {
        String valueOf;
        yq4Var.a();
        Context context = yq4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        yq4Var.a();
        String str2 = yq4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        yq4Var.a();
        m59 f = t4.f(context);
        yq4Var.a();
        return new rt(str2, new rl(packageName, str3, str, f, t4.c(context)));
    }
}
