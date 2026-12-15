package defpackage;

import android.content.Context;
public final class mb7 implements Runnable {
    public final byte a;
    public final wb7 b;
    public final Context c;

    public mb7(wb7 wb7Var, Context context, byte b) {
        this.a = b;
        this.b = wb7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        wb7 wb7Var = this.b;
        switch (b) {
            case 0:
                wb7Var.d0.a(false);
                bm.f3(new mb7(wb7Var, context, (byte) 1));
                return;
            default:
                if (bm.F1(context)) {
                    new rt8(43, wb7Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
