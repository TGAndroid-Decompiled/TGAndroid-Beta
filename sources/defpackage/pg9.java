package defpackage;

import android.content.Context;
public final class pg9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final b41 c;
    public final Context d;
    public final rtb e;

    public pg9(Runnable runnable, b41 b41Var, Context context, rtb rtbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = b41Var;
        this.d = context;
        this.e = rtbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rtb rtbVar = this.e;
        Context context = this.d;
        b41 b41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                b41Var.c(ol.O2(of6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 10), rtbVar)).j();
                return;
            case 1:
                runnable.run();
                b41Var.c(ol.O2(of6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 12), rtbVar)).j();
                return;
            default:
                runnable.run();
                b41Var.c(ol.O2(of6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 13), rtbVar)).j();
                return;
        }
    }
}
