package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class f0d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final g95 d;
    public final String e;
    public final fkc f;

    public f0d(WalletEngine2 walletEngine2, byte[] bArr, g95 g95Var, String str, fkc fkcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = g95Var;
        this.e = str;
        this.f = fkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.f;
        String str = this.e;
        g95 g95Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, g95Var, str, fkcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, g95Var, str, fkcVar);
                return;
        }
    }
}
