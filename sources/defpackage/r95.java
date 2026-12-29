package defpackage;

import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.Wallet.c;
public final class r95 implements Runnable {
    public final byte a;
    public final nbf b;

    public r95(c cVar, nbf nbfVar) {
        this.a = (byte) 0;
        this.b = nbfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nbf nbfVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                nbfVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                int i = LocalTranslate.a;
                nbfVar.a(null, Float.valueOf(0.0f));
                return;
            case 2:
                nbfVar.a(null, "CANCELLED");
                return;
            case 3:
                nbfVar.a(null, "EMPTY");
                return;
            case 4:
                nbfVar.a(Boolean.FALSE, null);
                return;
            case 5:
                nbfVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 6:
                nbfVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 7:
                ug4.b("StarsController.buy onCanceled");
                nm.h3(new r95(nbfVar, (byte) 4));
                return;
            case 8:
                nbfVar.a(null, Boolean.FALSE);
                return;
            case 9:
                nbfVar.a(null, "Wallet engine is closed");
                return;
            case 10:
                nbfVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                nbfVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 12:
                nbfVar.a(null, "Recovery phrase is required");
                return;
            case 13:
                nbfVar.a(null, "Transaction hash is required");
                return;
            case 14:
                nbfVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 15:
                nbfVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                nbfVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public r95(nbf nbfVar, byte b) {
        this.a = b;
        this.b = nbfVar;
    }
}
