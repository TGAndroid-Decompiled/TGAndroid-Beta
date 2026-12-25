package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class rra {
    public static final rra a = new Object();
    public static final ci3 b;

    static {
        t96 t96Var = new t96();
        t96Var.c(qra.class, oa0.a);
        t96Var.c(wra.class, pa0.a);
        t96Var.c(wb3.class, ma0.a);
        t96Var.c(tt.class, la0.a);
        t96Var.c(tl.class, ka0.a);
        t96Var.c(s49.class, na0.a);
        t96Var.d = true;
        b = new ci3(t96Var);
    }

    public static tt a(fr4 fr4Var) {
        String valueOf;
        fr4Var.a();
        Context context = fr4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        fr4Var.a();
        String str2 = fr4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        fr4Var.a();
        s49 f = t4.f(context);
        fr4Var.a();
        return new tt(str2, new tl(packageName, str3, str, f, t4.c(context)));
    }
}
