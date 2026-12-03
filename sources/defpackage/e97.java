package defpackage;

import android.content.Context;
public final class e97 implements Runnable {
    public final byte a;
    public final o97 b;
    public final Context c;

    public e97(o97 o97Var, Context context, byte b) {
        this.a = b;
        this.b = o97Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        o97 o97Var = this.b;
        switch (b) {
            case 0:
                o97Var.d0.a(false);
                ol.d3(new e97(o97Var, context, (byte) 1));
                return;
            default:
                if (ol.D1(context)) {
                    new cq8(43, o97Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
