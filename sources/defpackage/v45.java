package defpackage;

import org.telegram.ui.Wallet.c;
public final class v45 implements Runnable {
    public final byte a;
    public final ihc b;

    public v45(c cVar, ihc ihcVar) {
        this.a = (byte) 0;
        this.b = ihcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ihc ihcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                ihcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                ihcVar.a(null, "CANCELLED");
                return;
            case 2:
                ihcVar.a(null, "EMPTY");
                return;
            case 3:
                ihcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                ihcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                ihcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                zd4.b("StarsController.buy onCanceled");
                gl.d3(new v45(ihcVar, (byte) 3));
                return;
            case 7:
                ihcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                ihcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                ihcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                ihcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                ihcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                ihcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                ihcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                ihcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                ihcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public v45(ihc ihcVar, byte b) {
        this.a = b;
        this.b = ihcVar;
    }
}
