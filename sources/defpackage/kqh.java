package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class kqh {
    public static boolean a(b96 b96Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(b96Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && b96Var == b96.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(b96 b96Var) {
        b96[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (b96 b96Var2 : b96.values()) {
            ComponentName a = b96Var2.a(context);
            if (b96Var2 == b96Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
