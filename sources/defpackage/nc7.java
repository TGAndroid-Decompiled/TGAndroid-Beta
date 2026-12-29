package defpackage;

import android.content.Context;
public final class nc7 implements Runnable {
    public final byte a;
    public final wc7 b;
    public final Context c;

    public nc7(wc7 wc7Var, Context context, byte b) {
        this.a = b;
        this.b = wc7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        wc7 wc7Var = this.b;
        switch (b) {
            case 0:
                wc7Var.g0.a(false);
                nm.h3(new nc7(wc7Var, context, (byte) 1));
                return;
            default:
                if (nm.G1(context)) {
                    new dv8(43, wc7Var.g0.J, context).show();
                    return;
                }
                return;
        }
    }
}
