package defpackage;

import org.telegram.ui.Wallet.c;
public final class m85 implements Runnable {
    public final byte a;
    public final vpc b;

    public m85(c cVar, vpc vpcVar) {
        this.a = (byte) 0;
        this.b = vpcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                vpcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                vpcVar.a(null, "CANCELLED");
                return;
            case 2:
                vpcVar.a(null, "EMPTY");
                return;
            case 3:
                vpcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                vpcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                vpcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                zf4.b("StarsController.buy onCanceled");
                bm.g3(new m85(vpcVar, (byte) 3));
                return;
            case 7:
                vpcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                vpcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                vpcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                vpcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                vpcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                vpcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                vpcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                vpcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                vpcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public m85(vpc vpcVar, byte b) {
        this.a = b;
        this.b = vpcVar;
    }
}
