package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class m0f {
    public static boolean a(s66 s66Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(s66Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && s66Var == s66.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(s66 s66Var) {
        s66[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (s66 s66Var2 : s66.values()) {
            ComponentName a = s66Var2.a(context);
            if (s66Var2 == s66Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
