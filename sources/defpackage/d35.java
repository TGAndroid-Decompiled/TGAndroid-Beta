package defpackage;

import org.telegram.ui.Wallet.c;
public final class d35 implements Runnable {
    public final byte a;
    public final zec b;

    public d35(c cVar, zec zecVar) {
        this.a = (byte) 0;
        this.b = zecVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zec zecVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                zecVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                zecVar.a(null, "CANCELLED");
                return;
            case 2:
                zecVar.a(null, "EMPTY");
                return;
            case 3:
                zecVar.a(Boolean.FALSE, null);
                return;
            case 4:
                zecVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                zecVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                yc4.b("StarsController.buy onCanceled");
                gl.d3(new d35(zecVar, (byte) 3));
                return;
            case 7:
                zecVar.a(null, Boolean.FALSE);
                return;
            case 8:
                zecVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                zecVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                zecVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                zecVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                zecVar.a(null, "Transaction hash is required");
                return;
            case 13:
                zecVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                zecVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                zecVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public d35(zec zecVar, byte b) {
        this.a = b;
        this.b = zecVar;
    }
}
