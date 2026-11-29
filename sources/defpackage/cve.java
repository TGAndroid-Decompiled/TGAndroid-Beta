package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class cve {
    public static boolean a(d46 d46Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(d46Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && d46Var == d46.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(d46 d46Var) {
        d46[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (d46 d46Var2 : d46.values()) {
            ComponentName a = d46Var2.a(context);
            if (d46Var2 == d46Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
