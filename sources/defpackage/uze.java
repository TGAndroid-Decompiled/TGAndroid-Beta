package defpackage;

import android.content.SharedPreferences;
public abstract class uze {
    public static void a() {
        SharedPreferences.Editor edit = lj7.e1().edit();
        for (wm5 wm5Var : wm5.values()) {
            edit.remove(wm5Var.a);
        }
        edit.apply();
    }
}
