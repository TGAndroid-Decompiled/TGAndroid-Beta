package defpackage;

import android.content.Context;
public final class bj9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final m41 c;
    public final Context d;
    public final ewb e;

    public bj9(Runnable runnable, m41 m41Var, Context context, ewb ewbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = m41Var;
        this.d = context;
        this.e = ewbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ewb ewbVar = this.e;
        Context context = this.d;
        m41 m41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                m41Var.c(am.Q2(jh6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 10), ewbVar)).j();
                return;
            case 1:
                runnable.run();
                m41Var.c(am.Q2(jh6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 12), ewbVar)).j();
                return;
            default:
                runnable.run();
                m41Var.c(am.Q2(jh6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 13), ewbVar)).j();
                return;
        }
    }
}
