package defpackage;

import android.content.Context;
public final class gk9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final m41 c;
    public final Context d;
    public final yxb e;

    public gk9(Runnable runnable, m41 m41Var, Context context, yxb yxbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = m41Var;
        this.d = context;
        this.e = yxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yxb yxbVar = this.e;
        Context context = this.d;
        m41 m41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                m41Var.c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 10), yxbVar)).j();
                return;
            case 1:
                runnable.run();
                m41Var.c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 12), yxbVar)).j();
                return;
            default:
                runnable.run();
                m41Var.c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 13), yxbVar)).j();
                return;
        }
    }
}
