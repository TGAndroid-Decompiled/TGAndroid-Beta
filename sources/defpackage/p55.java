package defpackage;

import org.telegram.ui.Wallet.c;
public final class p55 implements Runnable {
    public final byte a;
    public final iic b;

    public p55(c cVar, iic iicVar) {
        this.a = (byte) 0;
        this.b = iicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iic iicVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                iicVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                iicVar.a(null, "CANCELLED");
                return;
            case 2:
                iicVar.a(null, "EMPTY");
                return;
            case 3:
                iicVar.a(Boolean.FALSE, null);
                return;
            case 4:
                iicVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                iicVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                ue4.b("StarsController.buy onCanceled");
                ol.d3(new p55(iicVar, (byte) 3));
                return;
            case 7:
                iicVar.a(null, Boolean.FALSE);
                return;
            case 8:
                iicVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                iicVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                iicVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                iicVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                iicVar.a(null, "Transaction hash is required");
                return;
            case 13:
                iicVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                iicVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                iicVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public p55(iic iicVar, byte b) {
        this.a = b;
        this.b = iicVar;
    }
}
