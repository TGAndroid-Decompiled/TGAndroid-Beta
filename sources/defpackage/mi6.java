package defpackage;

import android.content.SharedPreferences;
public final class mi6 implements Runnable {
    public final byte a;
    public final wi6 b;
    public final String c;
    public final l66 d;

    public mi6(wi6 wi6Var, String str, l66 l66Var, byte b) {
        this.a = b;
        this.b = wi6Var;
        this.c = str;
        this.d = l66Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l66 l66Var = this.d;
        String str = this.c;
        wi6 wi6Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new mi6(wi6Var, str, l66Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = pk7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                l66Var.run();
                wi6Var.Q = false;
                return;
        }
    }
}
