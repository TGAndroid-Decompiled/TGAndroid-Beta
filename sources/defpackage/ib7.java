package defpackage;

import android.content.Context;
public final class ib7 implements Runnable {
    public final byte a;
    public final sb7 b;
    public final Context c;

    public ib7(sb7 sb7Var, Context context, byte b) {
        this.a = b;
        this.b = sb7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                sb7Var.d0.a(false);
                bm.f3(new ib7(sb7Var, context, (byte) 1));
                return;
            default:
                if (bm.F1(context)) {
                    new ot8(43, sb7Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
