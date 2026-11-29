package defpackage;

import android.content.SharedPreferences;
public final class ed6 implements Runnable {
    public final byte a;
    public final nd6 b;
    public final String c;
    public final g16 d;

    public ed6(nd6 nd6Var, String str, g16 g16Var, byte b) {
        this.a = b;
        this.b = nd6Var;
        this.c = str;
        this.d = g16Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g16 g16Var = this.d;
        String str = this.c;
        nd6 nd6Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new ed6(nd6Var, str, g16Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = ye7.f1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                g16Var.run();
                nd6Var.Q = false;
                return;
        }
    }
}
