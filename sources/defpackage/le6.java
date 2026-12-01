package defpackage;

import android.content.SharedPreferences;
public final class le6 implements Runnable {
    public final byte a;
    public final ve6 b;
    public final String c;
    public final m26 d;

    public le6(ve6 ve6Var, String str, m26 m26Var, byte b) {
        this.a = b;
        this.b = ve6Var;
        this.c = str;
        this.d = m26Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m26 m26Var = this.d;
        String str = this.c;
        ve6 ve6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new le6(ve6Var, str, m26Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                m26Var.run();
                ve6Var.Q = false;
                return;
        }
    }
}
