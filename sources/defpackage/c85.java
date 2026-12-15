package defpackage;

import org.telegram.ui.Wallet.c;
public final class c85 implements Runnable {
    public final byte a;
    public final smc b;

    public c85(c cVar, smc smcVar) {
        this.a = (byte) 0;
        this.b = smcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        smc smcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                smcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                smcVar.a(null, "CANCELLED");
                return;
            case 2:
                smcVar.a(null, "EMPTY");
                return;
            case 3:
                smcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                smcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                smcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                cg4.b("StarsController.buy onCanceled");
                bm.f3(new c85(smcVar, (byte) 3));
                return;
            case 7:
                smcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                smcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                smcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                smcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                smcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                smcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                smcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                smcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                smcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public c85(smc smcVar, byte b) {
        this.a = b;
        this.b = smcVar;
    }
}
