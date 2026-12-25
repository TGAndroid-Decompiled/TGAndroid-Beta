package defpackage;

import android.content.SharedPreferences;
public final class ko6 implements Runnable {
    public final byte a;
    public final uo6 b;
    public final String c;
    public final jc6 d;

    public ko6(uo6 uo6Var, String str, jc6 jc6Var, byte b) {
        this.a = b;
        this.b = uo6Var;
        this.c = str;
        this.d = jc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jc6 jc6Var = this.d;
        String str = this.c;
        uo6 uo6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new ko6(uo6Var, str, jc6Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = cq7.g1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                jc6Var.run();
                uo6Var.Q = false;
                return;
        }
    }
}
