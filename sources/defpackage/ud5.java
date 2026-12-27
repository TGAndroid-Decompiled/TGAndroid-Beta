package defpackage;

import org.telegram.ui.Wallet.c;
public final class ud5 implements Runnable {
    public final byte a;
    public final jhe b;

    public ud5(c cVar, jhe jheVar) {
        this.a = (byte) 0;
        this.b = jheVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jhe jheVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                jheVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                jheVar.a(null, "CANCELLED");
                return;
            case 2:
                jheVar.a(null, "EMPTY");
                return;
            case 3:
                jheVar.a(Boolean.FALSE, null);
                return;
            case 4:
                jheVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                jheVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                mk4.b("StarsController.buy onCanceled");
                an.h3(new ud5(jheVar, (byte) 3));
                return;
            case 7:
                jheVar.a(null, Boolean.FALSE);
                return;
            case 8:
                jheVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                jheVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                jheVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                jheVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                jheVar.a(null, "Transaction hash is required");
                return;
            case 13:
                jheVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                jheVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                jheVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public ud5(jhe jheVar, byte b) {
        this.a = b;
        this.b = jheVar;
    }
}
