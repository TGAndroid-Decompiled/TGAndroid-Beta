package defpackage;

import org.telegram.ui.Wallet.c;
public final class j75 implements Runnable {
    public final byte a;
    public final qkc b;

    public j75(c cVar, qkc qkcVar) {
        this.a = (byte) 0;
        this.b = qkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qkc qkcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                qkcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                qkcVar.a(null, "CANCELLED");
                return;
            case 2:
                qkcVar.a(null, "EMPTY");
                return;
            case 3:
                qkcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                qkcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                qkcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                lf4.b("StarsController.buy onCanceled");
                am.f3(new j75(qkcVar, (byte) 3));
                return;
            case 7:
                qkcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                qkcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                qkcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                qkcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                qkcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                qkcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                qkcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                qkcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                qkcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public j75(qkc qkcVar, byte b) {
        this.a = b;
        this.b = qkcVar;
    }
}
