package defpackage;

import android.content.SharedPreferences;
public final class ai6 implements Runnable {
    public final byte a;
    public final ki6 b;
    public final String c;
    public final g66 d;

    public ai6(ki6 ki6Var, String str, g66 g66Var, byte b) {
        this.a = b;
        this.b = ki6Var;
        this.c = str;
        this.d = g66Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g66 g66Var = this.d;
        String str = this.c;
        ki6 ki6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new ai6(ki6Var, str, g66Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = gj7.g1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                g66Var.run();
                ki6Var.Q = false;
                return;
        }
    }
}
