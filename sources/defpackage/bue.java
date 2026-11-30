package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class bue {
    public static boolean a(i36 i36Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(i36Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && i36Var == i36.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(i36 i36Var) {
        i36[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (i36 i36Var2 : i36.values()) {
            ComponentName a = i36Var2.a(context);
            if (i36Var2 == i36Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
