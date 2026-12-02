package defpackage;

import android.content.Context;
public final class qg9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final b41 c;
    public final Context d;
    public final stb e;

    public qg9(Runnable runnable, b41 b41Var, Context context, stb stbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = b41Var;
        this.d = context;
        this.e = stbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        stb stbVar = this.e;
        Context context = this.d;
        b41 b41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                b41Var.c(ol.O2(pf6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 10), stbVar)).j();
                return;
            case 1:
                runnable.run();
                b41Var.c(ol.O2(pf6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 12), stbVar)).j();
                return;
            default:
                runnable.run();
                b41Var.c(ol.O2(pf6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 13), stbVar)).j();
                return;
        }
    }
}
