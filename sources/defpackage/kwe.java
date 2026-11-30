package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class kwe {
    public static boolean a(l46 l46Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(l46Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && l46Var == l46.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(l46 l46Var) {
        l46[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (l46 l46Var2 : l46.values()) {
            ComponentName a = l46Var2.a(context);
            if (l46Var2 == l46Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
