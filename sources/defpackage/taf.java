package defpackage;

import android.content.SharedPreferences;
public abstract class taf {
    public static void a() {
        SharedPreferences.Editor edit = ep7.e1().edit();
        for (rr5 rr5Var : rr5.values()) {
            edit.remove(rr5Var.a);
        }
        edit.apply();
    }
}
