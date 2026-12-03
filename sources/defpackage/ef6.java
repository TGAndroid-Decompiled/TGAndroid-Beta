package defpackage;

import android.content.SharedPreferences;
public final class ef6 implements Runnable {
    public final byte a;
    public final of6 b;
    public final String c;
    public final f36 d;

    public ef6(of6 of6Var, String str, f36 f36Var, byte b) {
        this.a = b;
        this.b = of6Var;
        this.c = str;
        this.d = f36Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f36 f36Var = this.d;
        String str = this.c;
        of6 of6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new ef6(of6Var, str, f36Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = yg7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                f36Var.run();
                of6Var.Q = false;
                return;
        }
    }
}
