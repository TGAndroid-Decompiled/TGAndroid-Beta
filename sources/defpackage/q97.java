package defpackage;

import android.content.Context;
public final class q97 implements Runnable {
    public final byte a;
    public final aa7 b;
    public final Context c;

    public q97(aa7 aa7Var, Context context, byte b) {
        this.a = b;
        this.b = aa7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        aa7 aa7Var = this.b;
        switch (b) {
            case 0:
                aa7Var.d0.a(false);
                pl.e3(new q97(aa7Var, context, (byte) 1));
                return;
            default:
                if (pl.E1(context)) {
                    new mr8(43, aa7Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
