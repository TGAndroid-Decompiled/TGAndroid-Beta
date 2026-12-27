package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class szg {
    public static boolean a(df6 df6Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(df6Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && df6Var == df6.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(df6 df6Var) {
        df6[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (df6 df6Var2 : df6.values()) {
            ComponentName a = df6Var2.a(context);
            if (df6Var2 == df6Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
