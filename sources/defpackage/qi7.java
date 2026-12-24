package defpackage;

import android.content.Context;
public final class qi7 implements Runnable {
    public final byte a;
    public final aj7 b;
    public final Context c;

    public qi7(aj7 aj7Var, Context context, byte b) {
        this.a = b;
        this.b = aj7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        aj7 aj7Var = this.b;
        switch (b) {
            case 0:
                aj7Var.g0.a(false);
                cn.g3(new qi7(aj7Var, context, (byte) 1));
                return;
            default:
                if (cn.G1(context)) {
                    new z19(43, aj7Var.g0.J, context).show();
                    return;
                }
                return;
        }
    }
}
