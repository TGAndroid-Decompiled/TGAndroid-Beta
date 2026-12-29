package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class etf implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final tc5 d;
    public final String e;
    public final nbf f;

    public etf(WalletEngine2 walletEngine2, byte[] bArr, tc5 tc5Var, String str, nbf nbfVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = tc5Var;
        this.e = str;
        this.f = nbfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nbf nbfVar = this.f;
        String str = this.e;
        tc5 tc5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, tc5Var, str, nbfVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, tc5Var, str, nbfVar);
                return;
        }
    }
}
