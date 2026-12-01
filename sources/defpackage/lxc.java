package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class lxc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final x75 d;
    public final String e;
    public final lhc f;

    public lxc(WalletEngine2 walletEngine2, byte[] bArr, x75 x75Var, String str, lhc lhcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = x75Var;
        this.e = str;
        this.f = lhcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lhc lhcVar = this.f;
        String str = this.e;
        x75 x75Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, x75Var, str, lhcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, x75Var, str, lhcVar);
                return;
        }
    }
}
