package defpackage;

import android.content.SharedPreferences;
public final class en6 implements Runnable {
    public final byte a;
    public final on6 b;
    public final String c;
    public final eb6 d;

    public en6(on6 on6Var, String str, eb6 eb6Var, byte b) {
        this.a = b;
        this.b = on6Var;
        this.c = str;
        this.d = eb6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eb6 eb6Var = this.d;
        String str = this.c;
        on6 on6Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new en6(on6Var, str, eb6Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = ep7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                eb6Var.run();
                on6Var.Q = false;
                return;
        }
    }
}
