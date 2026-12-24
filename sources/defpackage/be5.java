package defpackage;

import org.telegram.ui.Wallet.c;
public final class be5 implements Runnable {
    public final byte a;
    public final dyc b;

    public be5(c cVar, dyc dycVar) {
        this.a = (byte) 0;
        this.b = dycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dyc dycVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                dycVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                dycVar.a(null, "CANCELLED");
                return;
            case 2:
                dycVar.a(null, "EMPTY");
                return;
            case 3:
                dycVar.a(Boolean.FALSE, null);
                return;
            case 4:
                dycVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                dycVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                tk4.b("StarsController.buy onCanceled");
                cn.g3(new be5(dycVar, (byte) 3));
                return;
            case 7:
                dycVar.a(null, Boolean.FALSE);
                return;
            case 8:
                dycVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                dycVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                dycVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                dycVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                dycVar.a(null, "Transaction hash is required");
                return;
            case 13:
                dycVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                dycVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                dycVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public be5(dyc dycVar, byte b) {
        this.a = b;
        this.b = dycVar;
    }
}
