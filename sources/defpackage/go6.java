package defpackage;

import android.content.SharedPreferences;
public final class go6 implements Runnable {
    public final byte a;
    public final qo6 b;
    public final String c;
    public final ec6 d;

    public go6(qo6 qo6Var, String str, ec6 ec6Var, byte b) {
        this.a = b;
        this.b = qo6Var;
        this.c = str;
        this.d = ec6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ec6 ec6Var = this.d;
        String str = this.c;
        qo6 qo6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new go6(qo6Var, str, ec6Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = kq7.g1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                ec6Var.run();
                qo6Var.Q = false;
                return;
        }
    }
}
