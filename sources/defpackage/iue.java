package defpackage;

import android.content.SharedPreferences;
public abstract class iue {
    public static void a() {
        SharedPreferences.Editor edit = fg7.e1().edit();
        for (nj5 nj5Var : nj5.values()) {
            edit.remove(nj5Var.a);
        }
        edit.apply();
    }
}
