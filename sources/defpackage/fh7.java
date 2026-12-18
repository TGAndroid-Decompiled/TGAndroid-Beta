package defpackage;

import android.content.Context;
public final class fh7 implements Runnable {
    public final byte a;
    public final ph7 b;
    public final Context c;

    public fh7(ph7 ph7Var, Context context, byte b) {
        this.a = b;
        this.b = ph7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        ph7 ph7Var = this.b;
        switch (b) {
            case 0:
                ph7Var.g0.a(false);
                cm.f3(new fh7(ph7Var, context, (byte) 1));
                return;
            default:
                if (cm.F1(context)) {
                    new m09(43, ph7Var.g0.J, context).show();
                    return;
                }
                return;
        }
    }
}
