package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dq1 implements Runnable {
    public final byte a = 1;
    public final yv1 b;
    public final TLRPC.TL_error c;
    public final ppb d;
    public final qzc e;

    public dq1(yv1 yv1Var, ppb ppbVar, TLRPC.TL_error tL_error, qzc qzcVar) {
        this.b = yv1Var;
        this.d = ppbVar;
        this.c = tL_error;
        this.e = qzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qzc qzcVar = this.e;
        ppb ppbVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.t9(ppbVar, qzcVar, tL_error);
                return;
            default:
                yv1Var.v9(ppbVar, qzcVar, tL_error);
                return;
        }
    }

    public dq1(yv1 yv1Var, TLRPC.TL_error tL_error, ppb ppbVar, qzc qzcVar) {
        this.b = yv1Var;
        this.c = tL_error;
        this.d = ppbVar;
        this.e = qzcVar;
    }
}
