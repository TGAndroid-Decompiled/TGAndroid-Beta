package defpackage;

import android.content.SharedPreferences;
public final class ah6 implements Runnable {
    public final byte a;
    public final kh6 b;
    public final String c;
    public final b56 d;

    public ah6(kh6 kh6Var, String str, b56 b56Var, byte b) {
        this.a = b;
        this.b = kh6Var;
        this.c = str;
        this.d = b56Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b56 b56Var = this.d;
        String str = this.c;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ah6(kh6Var, str, b56Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = xi7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                b56Var.run();
                kh6Var.Q = false;
                return;
        }
    }
}
