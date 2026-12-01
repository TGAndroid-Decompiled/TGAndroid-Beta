package defpackage;

import org.telegram.ui.Wallet.c;
public final class v45 implements Runnable {
    public final byte a;
    public final ohc b;

    public v45(c cVar, ohc ohcVar) {
        this.a = (byte) 0;
        this.b = ohcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ohc ohcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                ohcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                ohcVar.a(null, "CANCELLED");
                return;
            case 2:
                ohcVar.a(null, "EMPTY");
                return;
            case 3:
                ohcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                ohcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                ohcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                zd4.b("StarsController.buy onCanceled");
                gl.d3(new v45(ohcVar, (byte) 3));
                return;
            case 7:
                ohcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                ohcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                ohcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                ohcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                ohcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                ohcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                ohcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                ohcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                ohcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public v45(ohc ohcVar, byte b) {
        this.a = b;
        this.b = ohcVar;
    }
}
