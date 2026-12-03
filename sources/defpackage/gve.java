package defpackage;

import android.content.SharedPreferences;
public abstract class gve {
    public static void a() {
        SharedPreferences.Editor edit = ah7.e1().edit();
        for (ik5 ik5Var : ik5.values()) {
            edit.remove(ik5Var.a);
        }
        edit.apply();
    }
}
