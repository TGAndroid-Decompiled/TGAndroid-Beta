package defpackage;

import android.content.Context;
public final class g97 implements Runnable {
    public final byte a;
    public final q97 b;
    public final Context c;

    public g97(q97 q97Var, Context context, byte b) {
        this.a = b;
        this.b = q97Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        q97 q97Var = this.b;
        switch (b) {
            case 0:
                q97Var.d0.a(false);
                pl.e3(new g97(q97Var, context, (byte) 1));
                return;
            default:
                if (pl.E1(context)) {
                    new dq8(43, q97Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
