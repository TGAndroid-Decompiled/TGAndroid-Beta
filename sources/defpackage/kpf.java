package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class kpf implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final rc5 d;
    public final String e;
    public final w7f f;

    public kpf(WalletEngine2 walletEngine2, byte[] bArr, rc5 rc5Var, String str, w7f w7fVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = rc5Var;
        this.e = str;
        this.f = w7fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w7f w7fVar = this.f;
        String str = this.e;
        rc5 rc5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, rc5Var, str, w7fVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, rc5Var, str, w7fVar);
                return;
        }
    }
}
