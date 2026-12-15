package defpackage;

import android.content.Context;
public final class pb7 implements Runnable {
    public final byte a;
    public final zb7 b;
    public final Context c;

    public pb7(zb7 zb7Var, Context context, byte b) {
        this.a = b;
        this.b = zb7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        zb7 zb7Var = this.b;
        switch (b) {
            case 0:
                zb7Var.d0.a(false);
                bm.f3(new pb7(zb7Var, context, (byte) 1));
                return;
            default:
                if (bm.F1(context)) {
                    new ut8(43, zb7Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
