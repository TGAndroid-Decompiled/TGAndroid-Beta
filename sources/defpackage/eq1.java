package defpackage;

import org.telegram.tgnet.TLRPC;
public final class eq1 implements Runnable {
    public final byte a = 1;
    public final yv1 b;
    public final TLRPC.TL_error c;
    public final wrb d;
    public final k2d e;

    public eq1(yv1 yv1Var, wrb wrbVar, TLRPC.TL_error tL_error, k2d k2dVar) {
        this.b = yv1Var;
        this.d = wrbVar;
        this.c = tL_error;
        this.e = k2dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k2d k2dVar = this.e;
        wrb wrbVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.t9(wrbVar, k2dVar, tL_error);
                return;
            default:
                yv1Var.v9(wrbVar, k2dVar, tL_error);
                return;
        }
    }

    public eq1(yv1 yv1Var, TLRPC.TL_error tL_error, wrb wrbVar, k2d k2dVar) {
        this.b = yv1Var;
        this.c = tL_error;
        this.d = wrbVar;
        this.e = k2dVar;
    }
}
