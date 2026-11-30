package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cva implements Runnable {
    public final byte a;
    public final kxa b;
    public final TLRPC.TL_payments_paymentResult c;

    public cva(kxa kxaVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                ce7.s1(kxaVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            default:
                ce7.s1(kxaVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
