package defpackage;

import android.content.SharedPreferences;
public final class nd6 implements Runnable {
    public final byte a;
    public final xd6 b;
    public final String c;
    public final o16 d;

    public nd6(xd6 xd6Var, String str, o16 o16Var, byte b) {
        this.a = b;
        this.b = xd6Var;
        this.c = str;
        this.d = o16Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o16 o16Var = this.d;
        String str = this.c;
        xd6 xd6Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new nd6(xd6Var, str, o16Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = ef7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                o16Var.run();
                xd6Var.Q = false;
                return;
        }
    }
}
