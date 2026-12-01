package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class uxe {
    public static boolean a(i56 i56Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(i56Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && i56Var == i56.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(i56 i56Var) {
        i56[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (i56 i56Var2 : i56.values()) {
            ComponentName a = i56Var2.a(context);
            if (i56Var2 == i56Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
