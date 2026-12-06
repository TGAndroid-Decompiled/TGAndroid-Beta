package defpackage;

import org.telegram.ui.Wallet.c;
public final class f65 implements Runnable {
    public final byte a;
    public final fkc b;

    public f65(c cVar, fkc fkcVar) {
        this.a = (byte) 0;
        this.b = fkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                fkcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                fkcVar.a(null, "CANCELLED");
                return;
            case 2:
                fkcVar.a(null, "EMPTY");
                return;
            case 3:
                fkcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                fkcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                fkcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                if4.b("StarsController.buy onCanceled");
                ul.e3(new f65(fkcVar, (byte) 3));
                return;
            case 7:
                fkcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                fkcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                fkcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                fkcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                fkcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                fkcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                fkcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                fkcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                fkcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public f65(fkc fkcVar, byte b) {
        this.a = b;
        this.b = fkcVar;
    }
}
