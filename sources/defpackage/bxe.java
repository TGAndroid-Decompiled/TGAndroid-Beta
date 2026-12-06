package defpackage;

import android.content.SharedPreferences;
public abstract class bxe {
    public static void a() {
        SharedPreferences.Editor edit = qh7.e1().edit();
        for (wk5 wk5Var : wk5.values()) {
            edit.remove(wk5Var.a);
        }
        edit.apply();
    }
}
