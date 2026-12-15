package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class u2f {
    public static boolean a(t86 t86Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(t86Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && t86Var == t86.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(t86 t86Var) {
        t86[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (t86 t86Var2 : t86.values()) {
            ComponentName a = t86Var2.a(context);
            if (t86Var2 == t86Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}
