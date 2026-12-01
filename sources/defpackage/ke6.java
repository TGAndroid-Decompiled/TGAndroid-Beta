package defpackage;

import android.content.SharedPreferences;
public final class ke6 implements Runnable {
    public final byte a;
    public final ue6 b;
    public final String c;
    public final l26 d;

    public ke6(ue6 ue6Var, String str, l26 l26Var, byte b) {
        this.a = b;
        this.b = ue6Var;
        this.c = str;
        this.d = l26Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l26 l26Var = this.d;
        String str = this.c;
        ue6 ue6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ke6(ue6Var, str, l26Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                l26Var.run();
                ue6Var.Q = false;
                return;
        }
    }
}
