package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
public abstract class qhf {
    public static nef a;
    public static SharedPreferences b;

    public static SharedPreferences a(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            sharedPreferences = b;
            if (sharedPreferences == null) {
                sharedPreferences = (SharedPreferences) dhf.a(new in7(context, (byte) 4));
                b = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static synchronized vgf b(agf agfVar) {
        vgf vgfVar;
        synchronized (qhf.class) {
            nef nefVar = a;
            if (nefVar == null) {
                nefVar = new nef((byte) 1);
                a = nefVar;
            }
            vgfVar = (vgf) nefVar.c(agfVar);
        }
        return vgfVar;
    }
}
