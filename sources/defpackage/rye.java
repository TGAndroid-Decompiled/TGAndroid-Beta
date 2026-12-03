package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class rye {
    public static boolean a(e66 e66Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(e66Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && e66Var == e66.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(e66 e66Var) {
        e66[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (e66 e66Var2 : e66.values()) {
            ComponentName a = e66Var2.a(context);
            if (e66Var2 == e66Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
