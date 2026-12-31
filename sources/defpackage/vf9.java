package defpackage;

import android.content.Context;
public final class vf9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final j41 c;
    public final Context d;
    public final wue e;

    public vf9(Runnable runnable, j41 j41Var, Context context, wue wueVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = j41Var;
        this.d = context;
        this.e = wueVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wue wueVar = this.e;
        Context context = this.d;
        j41 j41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                j41Var.c(pm.S2(rf6.M0(2131754480, null), -1, 2, new ch1(context, (byte) 10), wueVar)).j();
                return;
            case 1:
                runnable.run();
                j41Var.c(pm.S2(rf6.M0(2131754480, null), -1, 2, new ch1(context, (byte) 12), wueVar)).j();
                return;
            default:
                runnable.run();
                j41Var.c(pm.S2(rf6.M0(2131754480, null), -1, 2, new ch1(context, (byte) 13), wueVar)).j();
                return;
        }
    }
}
