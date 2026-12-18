package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class ddd implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final vf5 d;
    public final String e;
    public final rvc f;

    public ddd(WalletEngine2 walletEngine2, byte[] bArr, vf5 vf5Var, String str, rvc rvcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = vf5Var;
        this.e = str;
        this.f = rvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rvc rvcVar = this.f;
        String str = this.e;
        vf5 vf5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, vf5Var, str, rvcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, vf5Var, str, rvcVar);
                return;
        }
    }
}
