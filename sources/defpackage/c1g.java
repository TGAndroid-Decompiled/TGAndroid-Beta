package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class c1g implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final rjf c;
    public final coe d;
    public final String e;

    public c1g(WalletEngine2 walletEngine2, rjf rjfVar, coe coeVar, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = rjfVar;
        this.d = coeVar;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        coe coeVar = this.d;
        rjf rjfVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$prepareTonConnectTransfer$4(rjfVar, coeVar, str);
                return;
            case 1:
                walletEngine2.lambda$prepareTonConnectTransferPair$7(rjfVar, coeVar, str);
                return;
            default:
                walletEngine2.lambda$prepareSendNFT$28(rjfVar, coeVar, str);
                return;
        }
    }
}
