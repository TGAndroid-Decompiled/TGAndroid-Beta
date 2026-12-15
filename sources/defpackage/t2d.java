package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class t2d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final eb5 d;
    public final String e;
    public final smc f;

    public t2d(WalletEngine2 walletEngine2, byte[] bArr, eb5 eb5Var, String str, smc smcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = eb5Var;
        this.e = str;
        this.f = smcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        smc smcVar = this.f;
        String str = this.e;
        eb5 eb5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, eb5Var, str, smcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, eb5Var, str, smcVar);
                return;
        }
    }
}
