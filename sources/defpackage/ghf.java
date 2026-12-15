package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
public abstract class ghf {
    public static def a;
    public static SharedPreferences b;

    public static SharedPreferences a(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            sharedPreferences = b;
            if (sharedPreferences == null) {
                sharedPreferences = (SharedPreferences) tgf.a(new fn7(context, (byte) 4));
                b = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static synchronized lgf b(qff qffVar) {
        lgf lgfVar;
        synchronized (ghf.class) {
            def defVar = a;
            if (defVar == null) {
                defVar = new def((byte) 1);
                a = defVar;
            }
            lgfVar = (lgf) defVar.c(qffVar);
        }
        return lgfVar;
    }
}
