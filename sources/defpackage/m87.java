package defpackage;

import android.content.Context;
public final class m87 implements Runnable {
    public final byte a;
    public final w87 b;
    public final Context c;

    public m87(w87 w87Var, Context context, byte b) {
        this.a = b;
        this.b = w87Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        w87 w87Var = this.b;
        switch (b) {
            case 0:
                w87Var.d0.a(false);
                gl.d3(new m87(w87Var, context, (byte) 1));
                return;
            default:
                if (gl.D1(context)) {
                    new np8(43, w87Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
