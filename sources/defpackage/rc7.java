package defpackage;

import android.content.Context;
public final class rc7 implements Runnable {
    public final byte a;
    public final bd7 b;
    public final Context c;

    public rc7(bd7 bd7Var, Context context, byte b) {
        this.a = b;
        this.b = bd7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        bd7 bd7Var = this.b;
        switch (b) {
            case 0:
                bd7Var.d0.a(false);
                bm.g3(new rc7(bd7Var, context, (byte) 1));
                return;
            default:
                if (bm.G1(context)) {
                    new lv8(43, bd7Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
