package defpackage;

import android.content.SharedPreferences;
public abstract class sre {
    public static void a() {
        SharedPreferences.Editor edit = ye7.f1().edit();
        for (gi5 gi5Var : gi5.values()) {
            edit.remove(gi5Var.a);
        }
        edit.apply();
    }
}
