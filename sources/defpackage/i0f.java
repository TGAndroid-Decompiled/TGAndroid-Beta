package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class i0f {
    public static boolean a(n66 n66Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(n66Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && n66Var == n66.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(n66 n66Var) {
        n66[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (n66 n66Var2 : n66.values()) {
            ComponentName a = n66Var2.a(context);
            if (n66Var2 == n66Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
