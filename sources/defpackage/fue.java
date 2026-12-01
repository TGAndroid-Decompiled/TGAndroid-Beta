package defpackage;

import android.content.SharedPreferences;
public abstract class fue {
    public static void a() {
        SharedPreferences.Editor edit = fg7.e1().edit();
        for (mj5 mj5Var : mj5.values()) {
            edit.remove(mj5Var.a);
        }
        edit.apply();
    }
}
