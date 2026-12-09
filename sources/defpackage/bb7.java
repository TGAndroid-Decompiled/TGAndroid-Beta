package defpackage;

import android.content.Context;
public final class bb7 implements Runnable {
    public final byte a;
    public final lb7 b;
    public final Context c;

    public bb7(lb7 lb7Var, Context context, byte b) {
        this.a = b;
        this.b = lb7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        lb7 lb7Var = this.b;
        switch (b) {
            case 0:
                lb7Var.d0.a(false);
                bm.f3(new bb7(lb7Var, context, (byte) 1));
                return;
            default:
                if (bm.F1(context)) {
                    new ys8(43, lb7Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
