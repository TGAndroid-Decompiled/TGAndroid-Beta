package defpackage;

import android.content.SharedPreferences;
public final class ai6 implements Runnable {
    public final byte a;
    public final ki6 b;
    public final String c;
    public final z56 d;

    public ai6(ki6 ki6Var, String str, z56 z56Var, byte b) {
        this.a = b;
        this.b = ki6Var;
        this.c = str;
        this.d = z56Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z56 z56Var = this.d;
        String str = this.c;
        ki6 ki6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ai6(ki6Var, str, z56Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = oj7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                z56Var.run();
                ki6Var.Q = false;
                return;
        }
    }
}
