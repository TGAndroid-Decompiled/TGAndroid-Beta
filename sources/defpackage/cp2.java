package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public abstract class cp2 {
    public static final b33 a = new b33("CommonUtils", "", (byte) 1);

    public static String a(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException e) {
            String concat = "Exception thrown when trying to get app version ".concat(e.toString());
            b33 b33Var = a;
            if (Log.isLoggable(b33Var.a, 6)) {
                String str = b33Var.b;
                if (str != null) {
                    concat = str.concat(concat);
                }
                Log.e("CommonUtils", concat);
                return "";
            }
            return "";
        }
    }
}
