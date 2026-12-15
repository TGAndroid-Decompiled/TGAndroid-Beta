package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class i3f {
    public static boolean a(y86 y86Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(y86Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && y86Var == y86.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(y86 y86Var) {
        y86[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (y86 y86Var2 : y86.values()) {
            ComponentName a = y86Var2.a(context);
            if (y86Var2 == y86Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
