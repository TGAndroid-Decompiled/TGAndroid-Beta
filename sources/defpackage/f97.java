package defpackage;

import android.content.Context;
public final class f97 implements Runnable {
    public final byte a;
    public final p97 b;
    public final Context c;

    public f97(p97 p97Var, Context context, byte b) {
        this.a = b;
        this.b = p97Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        p97 p97Var = this.b;
        switch (b) {
            case 0:
                p97Var.d0.a(false);
                ol.d3(new f97(p97Var, context, (byte) 1));
                return;
            default:
                if (ol.D1(context)) {
                    new dq8(43, p97Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
