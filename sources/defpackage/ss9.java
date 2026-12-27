package defpackage;

import android.content.Context;
public final class ss9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final x51 c;
    public final Context d;
    public final krd e;

    public ss9(Runnable runnable, x51 x51Var, Context context, krd krdVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = x51Var;
        this.d = context;
        this.e = krdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        krd krdVar = this.e;
        Context context = this.d;
        x51 x51Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                x51Var.c(an.S2(qo6.M0(2131754480, null), -1, 2, new cj1(context, (byte) 10), krdVar)).j();
                return;
            case 1:
                runnable.run();
                x51Var.c(an.S2(qo6.M0(2131754480, null), -1, 2, new cj1(context, (byte) 12), krdVar)).j();
                return;
            default:
                runnable.run();
                x51Var.c(an.S2(qo6.M0(2131754480, null), -1, 2, new cj1(context, (byte) 13), krdVar)).j();
                return;
        }
    }
}
