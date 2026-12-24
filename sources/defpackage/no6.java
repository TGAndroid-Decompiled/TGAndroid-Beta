package defpackage;

import android.content.SharedPreferences;
public final class no6 implements Runnable {
    public final byte a;
    public final xo6 b;
    public final String c;
    public final mc6 d;

    public no6(xo6 xo6Var, String str, mc6 mc6Var, byte b) {
        this.a = b;
        this.b = xo6Var;
        this.c = str;
        this.d = mc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mc6 mc6Var = this.d;
        String str = this.c;
        xo6 xo6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new no6(xo6Var, str, mc6Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = pq7.f1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                mc6Var.run();
                xo6Var.Q = false;
                return;
        }
    }
}
