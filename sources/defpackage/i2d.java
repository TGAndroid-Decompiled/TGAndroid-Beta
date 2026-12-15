package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class i2d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final bb5 d;
    public final String e;
    public final jmc f;

    public i2d(WalletEngine2 walletEngine2, byte[] bArr, bb5 bb5Var, String str, jmc jmcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = bb5Var;
        this.e = str;
        this.f = jmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jmc jmcVar = this.f;
        String str = this.e;
        bb5 bb5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, bb5Var, str, jmcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, bb5Var, str, jmcVar);
                return;
        }
    }
}
