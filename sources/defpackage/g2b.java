package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g2b implements Runnable {
    public final byte a;
    public final s4b b;
    public final TLRPC.TL_payments_paymentResult c;

    public g2b(s4b s4bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = s4bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                lj7.s1(s4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                lj7.s1(s4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
