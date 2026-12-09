package defpackage;

import org.telegram.ui.Wallet.c;
public final class j75 implements Runnable {
    public final byte a;
    public final zkc b;

    public j75(c cVar, zkc zkcVar) {
        this.a = (byte) 0;
        this.b = zkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zkc zkcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                zkcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                zkcVar.a(null, "CANCELLED");
                return;
            case 2:
                zkcVar.a(null, "EMPTY");
                return;
            case 3:
                zkcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                zkcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                zkcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                mf4.b("StarsController.buy onCanceled");
                bm.f3(new j75(zkcVar, (byte) 3));
                return;
            case 7:
                zkcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                zkcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                zkcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                zkcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                zkcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                zkcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                zkcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                zkcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                zkcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public j75(zkc zkcVar, byte b) {
        this.a = b;
        this.b = zkcVar;
    }
}
