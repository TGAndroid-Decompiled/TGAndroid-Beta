package defpackage;

import android.content.Context;
public final class gr9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final d51 c;
    public final Context d;
    public final f6c e;

    public gr9(Runnable runnable, d51 d51Var, Context context, f6c f6cVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = d51Var;
        this.d = context;
        this.e = f6cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f6c f6cVar = this.e;
        Context context = this.d;
        d51 d51Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                d51Var.c(cm.Q2(on6.M0(2131754480, null), -1, 2, new di1(context, (byte) 10), f6cVar)).j();
                return;
            case 1:
                runnable.run();
                d51Var.c(cm.Q2(on6.M0(2131754480, null), -1, 2, new di1(context, (byte) 12), f6cVar)).j();
                return;
            default:
                runnable.run();
                d51Var.c(cm.Q2(on6.M0(2131754480, null), -1, 2, new di1(context, (byte) 13), f6cVar)).j();
                return;
        }
    }
}
