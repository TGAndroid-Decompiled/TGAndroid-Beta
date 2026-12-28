package defpackage;

import android.content.Context;
public final class hb7 implements Runnable {
    public final byte a;
    public final qb7 b;
    public final Context c;

    public hb7(qb7 qb7Var, Context context, byte b) {
        this.a = b;
        this.b = qb7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        qb7 qb7Var = this.b;
        switch (b) {
            case 0:
                qb7Var.g0.a(false);
                nm.h3(new hb7(qb7Var, context, (byte) 1));
                return;
            default:
                if (nm.G1(context)) {
                    new lt8(43, qb7Var.g0.J, context).show();
                    return;
                }
                return;
        }
    }
}
