package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tya implements Runnable {
    public final byte a;
    public final wza b;
    public final TLRPC.TL_payments_paymentResult c;

    public tya(wza wzaVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                ce7.s1(wzaVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                ce7.s1(wzaVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                ce7.s1(wzaVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                ce7.s1(wzaVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            default:
                ce7.s1(wzaVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
