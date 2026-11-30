package defpackage;

import android.content.SharedPreferences;
public abstract class fre {
    public static void a() {
        SharedPreferences.Editor edit = ce7.e1().edit();
        for (lh5 lh5Var : lh5.values()) {
            edit.remove(lh5Var.a);
        }
        edit.apply();
    }
}
