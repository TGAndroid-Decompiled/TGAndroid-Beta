package defpackage;

import android.content.Context;
public final class od9 implements Runnable {
    public final byte a;
    public final xn1 b;
    public final e31 c;
    public final Context d;
    public final f63 e;

    public od9(xn1 xn1Var, e31 e31Var, Context context, f63 f63Var, byte b) {
        this.a = b;
        this.b = xn1Var;
        this.c = e31Var;
        this.d = context;
        this.e = f63Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f63 f63Var = this.e;
        Context context = this.d;
        e31 e31Var = this.c;
        xn1 xn1Var = this.b;
        switch (b) {
            case 0:
                xn1Var.run();
                e31Var.c(gl.O2(sc6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 10), f63Var)).j();
                return;
            case 1:
                xn1Var.run();
                e31Var.c(gl.O2(sc6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 12), f63Var)).j();
                return;
            default:
                xn1Var.run();
                e31Var.c(gl.O2(sc6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 13), f63Var)).j();
                return;
        }
    }
}
