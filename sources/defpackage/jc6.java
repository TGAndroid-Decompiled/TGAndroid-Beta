package defpackage;

import android.content.SharedPreferences;
public final class jc6 implements Runnable {
    public final byte a;
    public final sc6 b;
    public final String c;
    public final l06 d;

    public jc6(sc6 sc6Var, String str, l06 l06Var, byte b) {
        this.a = b;
        this.b = sc6Var;
        this.c = str;
        this.d = l06Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l06 l06Var = this.d;
        String str = this.c;
        sc6 sc6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new jc6(sc6Var, str, l06Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = ce7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                l06Var.run();
                sc6Var.Q = false;
                return;
        }
    }
}
