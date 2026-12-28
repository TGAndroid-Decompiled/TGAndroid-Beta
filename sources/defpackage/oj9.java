package defpackage;

import android.content.Context;
public final class oj9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final u41 c;
    public final Context d;
    public final wie e;

    public oj9(Runnable runnable, u41 u41Var, Context context, wie wieVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = u41Var;
        this.d = context;
        this.e = wieVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wie wieVar = this.e;
        Context context = this.d;
        u41 u41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                u41Var.c(nm.S2(ki6.M0(2131754480, null), -1, 2, new qh1(context, (byte) 10), wieVar)).j();
                return;
            case 1:
                runnable.run();
                u41Var.c(nm.S2(ki6.M0(2131754480, null), -1, 2, new qh1(context, (byte) 12), wieVar)).j();
                return;
            default:
                runnable.run();
                u41Var.c(nm.S2(ki6.M0(2131754480, null), -1, 2, new qh1(context, (byte) 13), wieVar)).j();
                return;
        }
    }
}
