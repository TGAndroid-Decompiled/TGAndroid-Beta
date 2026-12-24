package defpackage;

import android.content.Context;
public final class em9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final j41 c;
    public final Context d;
    public final k0c e;

    public em9(Runnable runnable, j41 j41Var, Context context, k0c k0cVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = j41Var;
        this.d = context;
        this.e = k0cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k0c k0cVar = this.e;
        Context context = this.d;
        j41 j41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                j41Var.c(bm.R2(wi6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 10), k0cVar)).j();
                return;
            case 1:
                runnable.run();
                j41Var.c(bm.R2(wi6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 12), k0cVar)).j();
                return;
            default:
                runnable.run();
                j41Var.c(bm.R2(wi6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 13), k0cVar)).j();
                return;
        }
    }
}
