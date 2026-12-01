package defpackage;

import android.content.Context;
public final class l87 implements Runnable {
    public final byte a;
    public final v87 b;
    public final Context c;

    public l87(v87 v87Var, Context context, byte b) {
        this.a = b;
        this.b = v87Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        v87 v87Var = this.b;
        switch (b) {
            case 0:
                v87Var.d0.a(false);
                gl.d3(new l87(v87Var, context, (byte) 1));
                return;
            default:
                if (gl.D1(context)) {
                    new op8(43, v87Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
