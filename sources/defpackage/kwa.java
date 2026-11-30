package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kwa implements Runnable {
    public final byte a;
    public final sya b;
    public final TLRPC.TL_payments_paymentResult c;

    public kwa(sya syaVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                ef7.s1(syaVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            default:
                ef7.s1(syaVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
