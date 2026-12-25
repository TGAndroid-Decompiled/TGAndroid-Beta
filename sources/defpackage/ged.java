package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class ged implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final ah5 d;
    public final String e;
    public final vwc f;

    public ged(WalletEngine2 walletEngine2, byte[] bArr, ah5 ah5Var, String str, vwc vwcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = ah5Var;
        this.e = str;
        this.f = vwcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vwc vwcVar = this.f;
        String str = this.e;
        ah5 ah5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, ah5Var, str, vwcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, ah5Var, str, vwcVar);
                return;
        }
    }
}
