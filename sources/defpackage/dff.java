package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class dff {
    public static boolean a(if6 if6Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(if6Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && if6Var == if6.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(if6 if6Var) {
        if6[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (if6 if6Var2 : if6.values()) {
            ComponentName a = if6Var2.a(context);
            if (if6Var2 == if6Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
