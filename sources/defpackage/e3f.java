package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class e3f {
    public static boolean a(v86 v86Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(v86Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && v86Var == v86.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(v86 v86Var) {
        v86[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (v86 v86Var2 : v86.values()) {
            ComponentName a = v86Var2.a(context);
            if (v86Var2 == v86Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
