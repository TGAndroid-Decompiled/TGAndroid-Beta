package defpackage;

import org.telegram.tgnet.TLRPC;
public final class p4b implements Runnable {
    public final byte a;
    public final s5b b;
    public final TLRPC.TL_payments_paymentResult c;

    public p4b(s5b s5bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = s5bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        s5b s5bVar = this.b;
        switch (b) {
            case 0:
                xi7.s1(s5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                xi7.s1(s5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                xi7.s1(s5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                xi7.s1(s5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                xi7.s1(s5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
