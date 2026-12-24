package defpackage;

import android.content.SharedPreferences;
public abstract class b3f {
    public static void a() {
        SharedPreferences.Editor edit = pk7.e1().edit();
        for (kn5 kn5Var : kn5.values()) {
            edit.remove(kn5Var.a);
        }
        edit.apply();
    }
}
