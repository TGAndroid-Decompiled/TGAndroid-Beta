package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kva implements Runnable {
    public final byte a;
    public final sxa b;
    public final TLRPC.TL_payments_paymentResult c;

    public kva(sxa sxaVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                ye7.t1(sxaVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                ye7.t1(sxaVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
