package defpackage;

import org.telegram.ui.Wallet.c;
public final class q95 implements Runnable {
    public final byte a;
    public final w7f b;

    public q95(c cVar, w7f w7fVar) {
        this.a = (byte) 0;
        this.b = w7fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w7f w7fVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                w7fVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                w7fVar.a(null, "CANCELLED");
                return;
            case 2:
                w7fVar.a(null, "EMPTY");
                return;
            case 3:
                w7fVar.a(Boolean.FALSE, null);
                return;
            case 4:
                w7fVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                w7fVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                tg4.b("StarsController.buy onCanceled");
                nm.h3(new q95(w7fVar, (byte) 3));
                return;
            case 7:
                w7fVar.a(null, Boolean.FALSE);
                return;
            case 8:
                w7fVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                w7fVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                w7fVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                w7fVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                w7fVar.a(null, "Transaction hash is required");
                return;
            case 13:
                w7fVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                w7fVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                w7fVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public q95(w7f w7fVar, byte b) {
        this.a = b;
        this.b = w7fVar;
    }
}
