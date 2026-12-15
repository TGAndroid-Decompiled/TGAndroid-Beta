package defpackage;

import org.telegram.ui.Wallet.c;
public final class e85 implements Runnable {
    public final byte a;
    public final vmc b;

    public e85(c cVar, vmc vmcVar) {
        this.a = (byte) 0;
        this.b = vmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vmc vmcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                vmcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                vmcVar.a(null, "CANCELLED");
                return;
            case 2:
                vmcVar.a(null, "EMPTY");
                return;
            case 3:
                vmcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                vmcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                vmcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                cg4.b("StarsController.buy onCanceled");
                bm.f3(new e85(vmcVar, (byte) 3));
                return;
            case 7:
                vmcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                vmcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                vmcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                vmcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                vmcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                vmcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                vmcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                vmcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                vmcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public e85(vmc vmcVar, byte b) {
        this.a = b;
        this.b = vmcVar;
    }
}
