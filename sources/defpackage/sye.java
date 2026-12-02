package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class sye {
    public static boolean a(d66 d66Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(d66Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && d66Var == d66.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(d66 d66Var) {
        d66[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (d66 d66Var2 : d66.values()) {
            ComponentName a = d66Var2.a(context);
            if (d66Var2 == d66Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
