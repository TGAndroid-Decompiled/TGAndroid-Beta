package defpackage;

import android.content.SharedPreferences;
public final class hf6 implements Runnable {
    public final byte a;
    public final rf6 b;
    public final String c;
    public final y26 d;

    public hf6(rf6 rf6Var, String str, y26 y26Var, byte b) {
        this.a = b;
        this.b = rf6Var;
        this.c = str;
        this.d = y26Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y26 y26Var = this.d;
        String str = this.c;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new hf6(rf6Var, str, y26Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = gg7.g1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                y26Var.run();
                rf6Var.Q = false;
                return;
        }
    }
}
