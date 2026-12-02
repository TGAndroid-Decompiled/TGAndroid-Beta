package defpackage;

import org.telegram.ui.Wallet.c;
public final class q55 implements Runnable {
    public final byte a;
    public final jic b;

    public q55(c cVar, jic jicVar) {
        this.a = (byte) 0;
        this.b = jicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jic jicVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                jicVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                jicVar.a(null, "CANCELLED");
                return;
            case 2:
                jicVar.a(null, "EMPTY");
                return;
            case 3:
                jicVar.a(Boolean.FALSE, null);
                return;
            case 4:
                jicVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                jicVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                ve4.b("StarsController.buy onCanceled");
                ol.d3(new q55(jicVar, (byte) 3));
                return;
            case 7:
                jicVar.a(null, Boolean.FALSE);
                return;
            case 8:
                jicVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                jicVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                jicVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                jicVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                jicVar.a(null, "Transaction hash is required");
                return;
            case 13:
                jicVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                jicVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                jicVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public q55(jic jicVar, byte b) {
        this.a = b;
        this.b = jicVar;
    }
}
