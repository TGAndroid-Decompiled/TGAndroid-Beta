package defpackage;

import android.content.SharedPreferences;
public final class vi6 implements Runnable {
    public final byte a;
    public final fj6 b;
    public final String c;
    public final j66 d;

    public vi6(fj6 fj6Var, String str, j66 j66Var, byte b) {
        this.a = b;
        this.b = fj6Var;
        this.c = str;
        this.d = j66Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j66 j66Var = this.d;
        String str = this.c;
        fj6 fj6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new vi6(fj6Var, str, j66Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = mk7.g1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                j66Var.run();
                fj6Var.Q = false;
                return;
        }
    }
}
