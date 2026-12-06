package defpackage;

import android.content.SharedPreferences;
public final class vf6 implements Runnable {
    public final byte a;
    public final fg6 b;
    public final String c;
    public final v36 d;

    public vf6(fg6 fg6Var, String str, v36 v36Var, byte b) {
        this.a = b;
        this.b = fg6Var;
        this.c = str;
        this.d = v36Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v36 v36Var = this.d;
        String str = this.c;
        fg6 fg6Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new vf6(fg6Var, str, v36Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = qh7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                v36Var.run();
                fg6Var.Q = false;
                return;
        }
    }
}
