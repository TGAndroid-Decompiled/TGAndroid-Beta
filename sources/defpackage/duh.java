package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class duh {
    public static boolean a(f96 f96Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(f96Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && f96Var == f96.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(f96 f96Var) {
        f96[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (f96 f96Var2 : f96.values()) {
            ComponentName a = f96Var2.a(context);
            if (f96Var2 == f96Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
