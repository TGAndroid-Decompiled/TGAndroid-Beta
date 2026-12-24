package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class lgf {
    public static boolean a(lf6 lf6Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(lf6Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && lf6Var == lf6.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(lf6 lf6Var) {
        lf6[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (lf6 lf6Var2 : lf6.values()) {
            ComponentName a = lf6Var2.a(context);
            if (lf6Var2 == lf6Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
