package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class mxc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final w75 d;
    public final String e;
    public final ohc f;

    public mxc(WalletEngine2 walletEngine2, byte[] bArr, w75 w75Var, String str, ohc ohcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = w75Var;
        this.e = str;
        this.f = ohcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ohc ohcVar = this.f;
        String str = this.e;
        w75 w75Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, w75Var, str, ohcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, w75Var, str, ohcVar);
                return;
        }
    }
}
