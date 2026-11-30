package defpackage;

import android.content.Context;
public final class l77 implements Runnable {
    public final byte a;
    public final v77 b;
    public final Context c;

    public l77(v77 v77Var, Context context, byte b) {
        this.a = b;
        this.b = v77Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        v77 v77Var = this.b;
        switch (b) {
            case 0:
                v77Var.d0.a(false);
                hl.d3(new l77(v77Var, context, (byte) 1));
                return;
            default:
                if (hl.D1(context)) {
                    new io8(43, v77Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
