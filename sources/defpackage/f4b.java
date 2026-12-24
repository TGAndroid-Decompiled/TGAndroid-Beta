package defpackage;

import org.telegram.tgnet.TLRPC;
public final class f4b implements Runnable {
    public final byte a;
    public final o6b b;
    public final TLRPC.TL_payments_paymentResult c;

    public f4b(o6b o6bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                pk7.u1(o6bVar.a).b4(tL_payments_paymentResult.updates, false);
                return;
            default:
                pk7.u1(o6bVar.a).b4(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
