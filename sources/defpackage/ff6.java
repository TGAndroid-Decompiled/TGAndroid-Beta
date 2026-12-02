package defpackage;

import android.content.SharedPreferences;
public final class ff6 implements Runnable {
    public final byte a;
    public final pf6 b;
    public final String c;
    public final g36 d;

    public ff6(pf6 pf6Var, String str, g36 g36Var, byte b) {
        this.a = b;
        this.b = pf6Var;
        this.c = str;
        this.d = g36Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g36 g36Var = this.d;
        String str = this.c;
        pf6 pf6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new ff6(pf6Var, str, g36Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = zg7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                g36Var.run();
                pf6Var.Q = false;
                return;
        }
    }
}
