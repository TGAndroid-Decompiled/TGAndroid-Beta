package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b1b implements Runnable {
    public final byte a;
    public final h3b b;
    public final TLRPC.TL_payments_paymentResult c;

    public b1b(h3b h3bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                xi7.s1(h3bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                xi7.s1(h3bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
