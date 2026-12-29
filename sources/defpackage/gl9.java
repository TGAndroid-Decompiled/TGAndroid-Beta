package defpackage;

import android.content.Context;
public final class gl9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final v41 c;
    public final Context d;
    public final ule e;

    public gl9(Runnable runnable, v41 v41Var, Context context, ule uleVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = v41Var;
        this.d = context;
        this.e = uleVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ule uleVar = this.e;
        Context context = this.d;
        v41 v41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                v41Var.c(nm.S2(fj6.M0(2131754480, null), -1, 2, new rh1(context, (byte) 10), uleVar)).j();
                return;
            case 1:
                runnable.run();
                v41Var.c(nm.S2(fj6.M0(2131754480, null), -1, 2, new rh1(context, (byte) 12), uleVar)).j();
                return;
            default:
                runnable.run();
                v41Var.c(nm.S2(fj6.M0(2131754480, null), -1, 2, new rh1(context, (byte) 13), uleVar)).j();
                return;
        }
    }
}
