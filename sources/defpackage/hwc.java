package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class hwc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final z65 d;
    public final String e;
    public final ggc f;

    public hwc(WalletEngine2 walletEngine2, byte[] bArr, z65 z65Var, String str, ggc ggcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = z65Var;
        this.e = str;
        this.f = ggcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ggc ggcVar = this.f;
        String str = this.e;
        z65 z65Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, z65Var, str, ggcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, z65Var, str, ggcVar);
                return;
        }
    }
}
