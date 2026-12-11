package defpackage;

import android.content.SharedPreferences;
public abstract class nxe {
    public static void a() {
        SharedPreferences.Editor edit = li7.e1().edit();
        for (zl5 zl5Var : zl5.values()) {
            edit.remove(zl5Var.a);
        }
        edit.apply();
    }
}
