package defpackage;

import org.telegram.ui.Wallet.c;
public final class sc5 implements Runnable {
    public final byte a;
    public final rvc b;

    public sc5(c cVar, rvc rvcVar) {
        this.a = (byte) 0;
        this.b = rvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rvc rvcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                rvcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                rvcVar.a(null, "CANCELLED");
                return;
            case 2:
                rvcVar.a(null, "EMPTY");
                return;
            case 3:
                rvcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                rvcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                rvcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                pj4.b("StarsController.buy onCanceled");
                cm.f3(new sc5(rvcVar, (byte) 3));
                return;
            case 7:
                rvcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                rvcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                rvcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                rvcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                rvcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                rvcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                rvcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                rvcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                rvcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public sc5(rvc rvcVar, byte b) {
        this.a = b;
        this.b = rvcVar;
    }
}
