package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class n6f {
    public static boolean a(k96 k96Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(k96Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && k96Var == k96.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(k96 k96Var) {
        k96[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (k96 k96Var2 : k96.values()) {
            ComponentName a = k96Var2.a(context);
            if (k96Var2 == k96Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
