package defpackage;

import android.content.SharedPreferences;
public abstract class kze {
    public static void a() {
        SharedPreferences.Editor edit = ij7.e1().edit();
        for (um5 um5Var : um5.values()) {
            edit.remove(um5Var.a);
        }
        edit.apply();
    }
}
