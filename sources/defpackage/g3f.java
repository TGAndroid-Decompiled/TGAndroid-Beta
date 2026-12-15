package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class g3f {
    public static boolean a(w86 w86Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(w86Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && w86Var == w86.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(w86 w86Var) {
        w86[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (w86 w86Var2 : w86.values()) {
            ComponentName a = w86Var2.a(context);
            if (w86Var2 == w86Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
