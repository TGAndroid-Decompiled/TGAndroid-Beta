package defpackage;

import android.content.Context;
public final class gi9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final h41 c;
    public final Context d;
    public final nvb e;

    public gi9(Runnable runnable, h41 h41Var, Context context, nvb nvbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = h41Var;
        this.d = context;
        this.e = nvbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nvb nvbVar = this.e;
        Context context = this.d;
        h41 h41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                h41Var.c(ul.P2(fg6.M0(2131754480, null), -1, 2, new eh1(context, (byte) 10), nvbVar)).j();
                return;
            case 1:
                runnable.run();
                h41Var.c(ul.P2(fg6.M0(2131754480, null), -1, 2, new eh1(context, (byte) 12), nvbVar)).j();
                return;
            default:
                runnable.run();
                h41Var.c(ul.P2(fg6.M0(2131754480, null), -1, 2, new eh1(context, (byte) 13), nvbVar)).j();
                return;
        }
    }
}
