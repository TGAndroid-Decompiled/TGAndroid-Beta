package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
public abstract class shf {
    public static pef a;
    public static SharedPreferences b;

    public static SharedPreferences a(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            sharedPreferences = b;
            if (sharedPreferences == null) {
                sharedPreferences = (SharedPreferences) fhf.a(new jn7(context, (byte) 4));
                b = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static synchronized xgf b(cgf cgfVar) {
        xgf xgfVar;
        synchronized (shf.class) {
            pef pefVar = a;
            if (pefVar == null) {
                pefVar = new pef((byte) 1);
                a = pefVar;
            }
            xgfVar = (xgf) pefVar.c(cgfVar);
        }
        return xgfVar;
    }
}
