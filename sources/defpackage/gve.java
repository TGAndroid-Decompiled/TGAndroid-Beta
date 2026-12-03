package defpackage;

import android.content.SharedPreferences;
public abstract class gve {
    public static void a() {
        SharedPreferences.Editor edit = yg7.e1().edit();
        for (gk5 gk5Var : gk5.values()) {
            edit.remove(gk5Var.a);
        }
        edit.apply();
    }
}
