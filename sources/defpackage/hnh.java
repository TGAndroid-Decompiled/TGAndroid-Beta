package defpackage;

import android.content.SharedPreferences;
public abstract class hnh {
    public static void a() {
        SharedPreferences.Editor edit = gj7.g1().edit();
        for (an5 an5Var : an5.values()) {
            edit.remove(an5Var.a);
        }
        edit.apply();
    }
}
