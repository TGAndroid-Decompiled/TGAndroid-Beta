package defpackage;

import org.telegram.ui.Wallet.c;
public final class b85 implements Runnable {
    public final byte a;
    public final qmc b;

    public b85(c cVar, qmc qmcVar) {
        this.a = (byte) 0;
        this.b = qmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                qmcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                qmcVar.a(null, "CANCELLED");
                return;
            case 2:
                qmcVar.a(null, "EMPTY");
                return;
            case 3:
                qmcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                qmcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                qmcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                bg4.b("StarsController.buy onCanceled");
                bm.f3(new b85(qmcVar, (byte) 3));
                return;
            case 7:
                qmcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                qmcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                qmcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                qmcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                qmcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                qmcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                qmcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                qmcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                qmcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public b85(qmc qmcVar, byte b) {
        this.a = b;
        this.b = qmcVar;
    }
}
