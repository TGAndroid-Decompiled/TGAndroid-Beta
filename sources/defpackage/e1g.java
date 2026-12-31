package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class e1g implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final z95 d;
    public final String e;
    public final rjf f;

    public e1g(WalletEngine2 walletEngine2, byte[] bArr, z95 z95Var, String str, rjf rjfVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = z95Var;
        this.e = str;
        this.f = rjfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rjf rjfVar = this.f;
        String str = this.e;
        z95 z95Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, z95Var, str, rjfVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, z95Var, str, rjfVar);
                return;
        }
    }
}
