package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class txe {
    public static boolean a(j56 j56Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(j56Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && j56Var == j56.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(j56 j56Var) {
        j56[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (j56 j56Var2 : j56.values()) {
            ComponentName a = j56Var2.a(context);
            if (j56Var2 == j56Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
