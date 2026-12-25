package defpackage;

import org.telegram.tgnet.TLRPC;
public final class veb implements Runnable {
    public final byte a;
    public final zfb b;
    public final TLRPC.TL_payments_paymentResult c;

    public veb(zfb zfbVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = zfbVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        zfb zfbVar = this.b;
        switch (b) {
            case 0:
                cq7.w1(zfbVar.a).e4(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                cq7.w1(zfbVar.a).e4(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                cq7.w1(zfbVar.a).e4(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                cq7.w1(zfbVar.a).e4(tL_payments_paymentResult.updates, false);
                return;
            default:
                cq7.w1(zfbVar.a).e4(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
