package defpackage;

import android.content.SharedPreferences;
public abstract class nwg {
    public static void a() {
        SharedPreferences.Editor edit = kq7.g1().edit();
        for (ps5 ps5Var : ps5.values()) {
            edit.remove(ps5Var.a);
        }
        edit.apply();
    }
}
