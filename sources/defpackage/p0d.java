package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class p0d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final ka5 d;
    public final String e;
    public final qkc f;

    public p0d(WalletEngine2 walletEngine2, byte[] bArr, ka5 ka5Var, String str, qkc qkcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = ka5Var;
        this.e = str;
        this.f = qkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qkc qkcVar = this.f;
        String str = this.e;
        ka5 ka5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, ka5Var, str, qkcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, ka5Var, str, qkcVar);
                return;
        }
    }
}
