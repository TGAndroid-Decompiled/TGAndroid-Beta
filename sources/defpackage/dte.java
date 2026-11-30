package defpackage;

import android.content.SharedPreferences;
public abstract class dte {
    public static void a() {
        SharedPreferences.Editor edit = ef7.e1().edit();
        for (pi5 pi5Var : pi5.values()) {
            edit.remove(pi5Var.a);
        }
        edit.apply();
    }
}
