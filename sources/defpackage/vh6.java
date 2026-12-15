package defpackage;

import android.content.SharedPreferences;
public final class vh6 implements Runnable {
    public final byte a;
    public final fi6 b;
    public final String c;
    public final u56 d;

    public vh6(fi6 fi6Var, String str, u56 u56Var, byte b) {
        this.a = b;
        this.b = fi6Var;
        this.c = str;
        this.d = u56Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u56 u56Var = this.d;
        String str = this.c;
        fi6 fi6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new vh6(fi6Var, str, u56Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = ij7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                u56Var.run();
                fi6Var.Q = false;
                return;
        }
    }
}
