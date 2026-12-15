package defpackage;

import android.content.Context;
public final class nb7 implements Runnable {
    public final byte a;
    public final xb7 b;
    public final Context c;

    public nb7(xb7 xb7Var, Context context, byte b) {
        this.a = b;
        this.b = xb7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        xb7 xb7Var = this.b;
        switch (b) {
            case 0:
                xb7Var.d0.a(false);
                bm.f3(new nb7(xb7Var, context, (byte) 1));
                return;
            default:
                if (bm.F1(context)) {
                    new st8(43, xb7Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
