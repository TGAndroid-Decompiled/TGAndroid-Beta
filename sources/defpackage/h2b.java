package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h2b implements Runnable {
    public final byte a;
    public final t4b b;
    public final TLRPC.TL_payments_paymentResult c;

    public h2b(t4b t4bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                mj7.s1(t4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                mj7.s1(t4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
