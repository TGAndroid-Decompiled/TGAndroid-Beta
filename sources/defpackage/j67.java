package defpackage;

import android.content.Context;
public final class j67 implements Runnable {
    public final byte a;
    public final t67 b;
    public final Context c;

    public j67(t67 t67Var, Context context, byte b) {
        this.a = b;
        this.b = t67Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        t67 t67Var = this.b;
        switch (b) {
            case 0:
                t67Var.d0.a(false);
                gl.d3(new j67(t67Var, context, (byte) 1));
                return;
            default:
                if (gl.D1(context)) {
                    new an8(43, t67Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
