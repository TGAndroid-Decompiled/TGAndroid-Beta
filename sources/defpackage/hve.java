package defpackage;

import android.content.SharedPreferences;
public abstract class hve {
    public static void a() {
        SharedPreferences.Editor edit = zg7.e1().edit();
        for (hk5 hk5Var : hk5.values()) {
            edit.remove(hk5Var.a);
        }
        edit.apply();
    }
}
