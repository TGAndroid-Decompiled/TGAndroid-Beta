package defpackage;

import org.telegram.tgnet.TLRPC;
public final class e1b implements Runnable {
    public final byte a;
    public final i2b b;
    public final TLRPC.TL_payments_paymentResult c;

    public e1b(i2b i2bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = i2bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        i2b i2bVar = this.b;
        switch (b) {
            case 0:
                fg7.s1(i2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                fg7.s1(i2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                fg7.s1(i2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                fg7.s1(i2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            default:
                fg7.s1(i2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
