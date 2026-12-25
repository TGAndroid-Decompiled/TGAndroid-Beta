package defpackage;

import android.content.Context;
public final class ci7 implements Runnable {
    public final byte a;
    public final mi7 b;
    public final Context c;

    public ci7(mi7 mi7Var, Context context, byte b) {
        this.a = b;
        this.b = mi7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        mi7 mi7Var = this.b;
        switch (b) {
            case 0:
                mi7Var.g0.a(false);
                cn.g3(new ci7(mi7Var, context, (byte) 1));
                return;
            default:
                if (cn.G1(context)) {
                    new a19(43, mi7Var.g0.J, context).show();
                    return;
                }
                return;
        }
    }
}
