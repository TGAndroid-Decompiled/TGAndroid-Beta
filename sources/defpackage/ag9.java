package defpackage;

import android.content.Context;
public final class ag9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final p31 c;
    public final Context d;
    public final atb e;

    public ag9(Runnable runnable, p31 p31Var, Context context, atb atbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = p31Var;
        this.d = context;
        this.e = atbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        atb atbVar = this.e;
        Context context = this.d;
        p31 p31Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                p31Var.c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 10), atbVar)).j();
                return;
            case 1:
                runnable.run();
                p31Var.c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 12), atbVar)).j();
                return;
            default:
                runnable.run();
                p31Var.c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 13), atbVar)).j();
                return;
        }
    }
}
