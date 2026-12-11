package defpackage;

import android.content.Context;
public final class na7 implements Runnable {
    public final byte a;
    public final ya7 b;
    public final Context c;

    public na7(ya7 ya7Var, Context context, byte b) {
        this.a = b;
        this.b = ya7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        ya7 ya7Var = this.b;
        switch (b) {
            case 0:
                ya7Var.d0.a(false);
                am.f3(new na7(ya7Var, context, (byte) 1));
                return;
            default:
                if (am.F1(context)) {
                    new os8(43, ya7Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
