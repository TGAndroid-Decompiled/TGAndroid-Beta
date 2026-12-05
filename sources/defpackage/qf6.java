package defpackage;

import android.content.SharedPreferences;
public final class qf6 implements Runnable {
    public final byte a;
    public final ag6 b;
    public final String c;
    public final q36 d;

    public qf6(ag6 ag6Var, String str, q36 q36Var, byte b) {
        this.a = b;
        this.b = ag6Var;
        this.c = str;
        this.d = q36Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q36 q36Var = this.d;
        String str = this.c;
        ag6 ag6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new qf6(ag6Var, str, q36Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = kh7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                q36Var.run();
                ag6Var.Q = false;
                return;
        }
    }
}
