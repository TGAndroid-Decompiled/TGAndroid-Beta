package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class rye {
    public static boolean a(c66 c66Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(c66Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && c66Var == c66.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(c66 c66Var) {
        c66[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (c66 c66Var2 : c66.values()) {
            ComponentName a = c66Var2.a(context);
            if (c66Var2 == c66Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
