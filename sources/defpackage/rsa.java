package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class rsa {
    public static final rsa a = new Object();
    public static final ei3 b;

    static {
        w96 w96Var = new w96();
        w96Var.c(qsa.class, oa0.a);
        w96Var.c(wsa.class, pa0.a);
        w96Var.c(yb3.class, ma0.a);
        w96Var.c(tt.class, la0.a);
        w96Var.c(tl.class, ka0.a);
        w96Var.c(r59.class, na0.a);
        w96Var.d = true;
        b = new ei3(w96Var);
    }

    public static tt a(hr4 hr4Var) {
        String valueOf;
        hr4Var.a();
        Context context = hr4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        hr4Var.a();
        String str2 = hr4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        hr4Var.a();
        r59 f = t4.f(context);
        hr4Var.a();
        return new tt(str2, new tl(packageName, str3, str, f, t4.c(context)));
    }
}
