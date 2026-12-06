package defpackage;

import org.telegram.tgnet.TLRPC;
public final class f0b implements Runnable {
    public final byte a;
    public final m2b b;
    public final TLRPC.TL_payments_paymentResult c;

    public f0b(m2b m2bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                qh7.s1(m2bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                qh7.s1(m2bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
