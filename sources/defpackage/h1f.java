package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class h1f {
    public static boolean a(z76 z76Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(z76Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && z76Var == z76.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(z76 z76Var) {
        z76[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (z76 z76Var2 : z76.values()) {
            ComponentName a = z76Var2.a(context);
            if (z76Var2 == z76Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
