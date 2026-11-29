package defpackage;

import android.content.Context;
public final class d77 implements Runnable {
    public final byte a;
    public final n77 b;
    public final Context c;

    public d77(n77 n77Var, Context context, byte b) {
        this.a = b;
        this.b = n77Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        n77 n77Var = this.b;
        switch (b) {
            case 0:
                n77Var.d0.a(false);
                hm.c3(new d77(n77Var, context, (byte) 1));
                return;
            default:
                if (hm.C1(context)) {
                    new jn8(43, n77Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
