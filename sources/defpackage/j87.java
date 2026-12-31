package defpackage;

import android.content.Context;
public final class j87 implements Runnable {
    public final byte a;
    public final s87 b;
    public final Context c;

    public j87(s87 s87Var, Context context, byte b) {
        this.a = b;
        this.b = s87Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        s87 s87Var = this.b;
        switch (b) {
            case 0:
                s87Var.g0.a(false);
                pm.h3(new j87(s87Var, context, (byte) 1));
                return;
            default:
                if (pm.G1(context)) {
                    new gq8(43, s87Var.g0.J, context).show();
                    return;
                }
                return;
        }
    }
}
