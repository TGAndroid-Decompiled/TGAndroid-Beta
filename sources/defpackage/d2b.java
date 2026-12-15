package defpackage;

import org.telegram.tgnet.TLRPC;
public final class d2b implements Runnable {
    public final byte a;
    public final p4b b;
    public final TLRPC.TL_payments_paymentResult c;

    public d2b(p4b p4bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                ij7.s1(p4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                ij7.s1(p4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
