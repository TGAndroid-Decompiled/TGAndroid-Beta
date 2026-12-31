package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class f2i {
    public static boolean a(u56 u56Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(u56Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && u56Var == u56.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(u56 u56Var) {
        u56[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (u56 u56Var2 : u56.values()) {
            ComponentName a = u56Var2.a(context);
            if (u56Var2 == u56Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
