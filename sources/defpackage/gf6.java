package defpackage;

import android.content.SharedPreferences;
public final class gf6 implements Runnable {
    public final byte a;
    public final qf6 b;
    public final String c;
    public final h36 d;

    public gf6(qf6 qf6Var, String str, h36 h36Var, byte b) {
        this.a = b;
        this.b = qf6Var;
        this.c = str;
        this.d = h36Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h36 h36Var = this.d;
        String str = this.c;
        qf6 qf6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new gf6(qf6Var, str, h36Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = ah7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                h36Var.run();
                qf6Var.Q = false;
                return;
        }
    }
}
